package com.rhafa.recipebox

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment

class RecipeListFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_recipe_list, container, false)

        val listView = view.findViewById<ListView>(R.id.recipeList)

        val recipeNames = arrayOf("Nasi Goreng", "Mie Goreng", "Nasi Gila")

        val recipeImages = intArrayOf(
            R.drawable.nasigoreng,
            R.drawable.miegoreng,
            R.drawable.nasigila
        )

        val adapter = object : ArrayAdapter<String>(
            requireContext(),
            R.layout.list_item_recipe,
            R.id.recipeName,
            recipeNames
        ) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val itemView = layoutInflater.inflate(R.layout.list_item_recipe, parent, false)

                val image = itemView.findViewById<ImageView>(R.id.recipeImage)
                val name = itemView.findViewById<TextView>(R.id.recipeName)

                image.setImageResource(recipeImages[position])
                name.text = recipeNames[position]

                return itemView
            }
        }

        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val fragment = RecipeDetailFragment.newInstance(position)

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit()
        }

        return view
    }
}