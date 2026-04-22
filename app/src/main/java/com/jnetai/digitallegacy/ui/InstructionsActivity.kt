package com.jnetai.digitallegacy.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import com.jnetai.digitallegacy.LegacyApp
import com.jnetai.digitallegacy.databinding.ActivityInstructionsBinding
import com.jnetai.digitallegacy.databinding.ItemInstructionBinding
import com.jnetai.digitallegacy.model.FinalInstruction
import com.jnetai.digitallegacy.model.InstructionCategory
import kotlinx.coroutines.launch

class InstructionsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityInstructionsBinding
    private val app get() = application as LegacyApp

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityInstructionsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Final Instructions"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val adapter = InstrAdapter({ i -> toggleComplete(i) }, { i -> deleteInstr(i) })
        binding.instructionRecycler.adapter = adapter

        lifecycleScope.launch {
            adapter.items = app.database.dao().getAllInstructions()
            adapter.notifyDataSetChanged()
        }

        binding.addButton.setOnClickListener { showAddDialog() }
    }

    private fun showAddDialog() {
        val title = binding.titleEdit.text?.toString()?.trim() ?: ""
        val content = binding.contentEdit.text?.toString()?.trim() ?: ""
        if (title.isBlank()) { Toast.makeText(this, "Title required", Toast.LENGTH_SHORT).show(); return }

        lifecycleScope.launch {
            app.database.dao().insertInstruction(FinalInstruction(title = title, content = content))
            (binding.instructionRecycler.adapter as InstrAdapter).let { a ->
                a.items = app.database.dao().getAllInstructions(); a.notifyDataSetChanged()
            }
            binding.titleEdit.text?.clear()
            binding.contentEdit.text?.clear()
        }
    }

    private fun toggleComplete(i: FinalInstruction) {
        lifecycleScope.launch {
            app.database.dao().updateInstruction(i.copy(completed = !i.completed))
            (binding.instructionRecycler.adapter as InstrAdapter).let { a ->
                a.items = app.database.dao().getAllInstructions(); a.notifyDataSetChanged()
            }
        }
    }

    private fun deleteInstr(i: FinalInstruction) {
        AlertDialog.Builder(this).setTitle("Delete '${i.title}'?").setPositiveButton("Delete") { _, _ ->
            lifecycleScope.launch { app.database.dao().deleteInstruction(i); refreshList() }
        }.setNegativeButton("Cancel", null).show()
    }

    private fun refreshList() { lifecycleScope.launch {
        (binding.instructionRecycler.adapter as InstrAdapter).let { a ->
            a.items = app.database.dao().getAllInstructions(); a.notifyDataSetChanged()
        }
    }}

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}

class InstrAdapter(val onToggle: (FinalInstruction) -> Unit, val onDelete: (FinalInstruction) -> Unit) : RecyclerView.Adapter<InstrAdapter.VH>() {
    var items: List<FinalInstruction> = emptyList()
    inner class VH(val binding: ItemInstructionBinding) : RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(ItemInstructionBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    override fun getItemCount() = items.size
    override fun onBindViewHolder(h: VH, pos: Int) {
        val i = items[pos]
        h.binding.titleText.text = i.title
        h.binding.contentText.text = i.content
        h.binding.completedCheck.setOnCheckedChangeListener(null)
        h.binding.completedCheck.isChecked = i.completed
        h.binding.completedCheck.setOnCheckedChangeListener { _, _ -> onToggle(i) }
        h.binding.root.setOnLongClickListener { onDelete(i); true }
    }
}