package com.rhafa.recipebox

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment

class RecipeDetailFragment : Fragment() {

    companion object {
        fun newInstance(position: Int): RecipeDetailFragment {
            val fragment = RecipeDetailFragment()
            val bundle = Bundle()
            bundle.putInt("position", position)
            fragment.arguments = bundle
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_recipe_detail, container, false)

        val position = arguments?.getInt("position") ?: 0

        val title = view.findViewById<TextView>(R.id.recipeTitle)
        val desc = view.findViewById<TextView>(R.id.recipeDescription)
        val image = view.findViewById<ImageView>(R.id.recipeImage)

        val titles = arrayOf("Nasi Goreng", "Mie Goreng", "Nasi Gila")

        val images = intArrayOf(
            R.drawable.nasigoreng,
            R.drawable.miegoreng,
            R.drawable.nasigila
        )

        val descriptions = arrayOf(

            "\nBahan:\n- Nasi putih\n- Telur\n- Bawang putih\n- Kecap manis\n- Garam & merica\n- Minyak goreng\n\nCara singkat:\nTumis bawang putih → masukkan telur → tambahkan nasi → beri kecap, garam, merica → aduk sampai matang.",

            "\n\nBahan:\n- Mie instan / mie telur\n- Telur\n- Bawang putih\n- Kecap manis\n- Sayur (kol/sawi)\n- Minyak\n\nCara singkat:\nRebus mie → tumis bawang → masukkan telur & sayur → tambahkan mie → beri kecap → aduk rata.",

            "\n\nBahan:\n- Nasi putih\n- Sosis & bakso\n- Telur\n- Bawang putih\n- Cabai\n- Kecap manis\n- Garam\n\nCara singkat:\nTumis bawang & cabai → masukkan sosis, bakso → tambah telur → masukkan nasi → beri kecap & garam → aduk sampai matang."
        )

        title.text = titles[position]
        desc.text = descriptions[position]
        image.setImageResource(images[position])

        return view
    }
}