package com.prakriti.sahayak.data.local.json

import android.content.Context
import com.prakriti.sahayak.domain.entities.JeevamrutRecipe
import dagger.hilt.android.qualifiers.ApplicationContext
import org.json.JSONObject
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RecipeFormulaProvider @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var formulaData: FormulaData? = null
    
    fun loadFormulas(): FormulaData {
        if (formulaData == null) {
            val jsonString = context.assets.open("recipe_formulas.json")
                .bufferedReader()
                .use { it.readText() }
            
            val jsonObject = JSONObject(jsonString)
            val formulasArray = jsonObject.getJSONArray("formulas")
            val firstFormula = formulasArray.getJSONObject(0)
            val ingredients = firstFormula.getJSONObject("ingredients")
            
            formulaData = FormulaData(
                id = firstFormula.getString("id"),
                name = firstFormula.getString("name"),
                targetAreaAcres = firstFormula.getDouble("targetAreaAcres"),
                cowDungKg = ingredients.getDouble("cowDungKg"),
                cowUrineLiters = ingredients.getDouble("cowUrineLiters"),
                jaggeryKg = ingredients.getDouble("jaggeryKg"),
                pulseFlourKg = ingredients.getDouble("pulseFlourKg"),
                livingSoilKg = ingredients.getDouble("livingSoilKg"),
                waterLiters = ingredients.getDouble("waterLiters")
            )
        }
        return formulaData!!
    }
    
    fun calculateRecipe(
        cowCount: Int,
        buffaloCount: Int,
        landSizeAcres: Double
    ): JeevamrutRecipe {
        val formula = loadFormulas()
        
        // Scale the base formula by land size
        val scaleFactor = landSizeAcres / formula.targetAreaAcres
        
        return JeevamrutRecipe(
            cowDungKg = formula.cowDungKg * scaleFactor,
            cowUrineLiters = formula.cowUrineLiters * scaleFactor,
            jaggeryKg = formula.jaggeryKg * scaleFactor,
            pulseFlourKg = formula.pulseFlourKg * scaleFactor,
            soilKg = formula.livingSoilKg * scaleFactor,
            waterLiters = formula.waterLiters * scaleFactor
        )
    }
    
    data class FormulaData(
        val id: String,
        val name: String,
        val targetAreaAcres: Double,
        val cowDungKg: Double,
        val cowUrineLiters: Double,
        val jaggeryKg: Double,
        val pulseFlourKg: Double,
        val livingSoilKg: Double,
        val waterLiters: Double
    )
}
