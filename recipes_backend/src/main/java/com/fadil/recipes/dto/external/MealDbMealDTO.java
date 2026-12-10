package com.fadil.recipes.dto.external;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true) //EN CAS DE ADD D'UN NEW CHAMP PAR LE FOURNISSEUR, L'APP NE PLANTE PAS (ROBUSTESSE).
public class MealDbMealDTO {

    //LES 04 CHAMPS DÉCLARÉS SONT CEUX NOUS AVONS BESOIN. LE RESTE PASSE PAR LA map OU EST IGNORÉ.

    private String idMeal;              //Id
    private String strMeal;             //Nom
    private String strMealThumb;        //Image
    private String strInstructions;     //Instructions

    //RECEVOIR LES AUTRES CHAMPS DU JSON strIngredient1...20, strMeasure1...20, etc.
    private final Map<String, String> extraFields = new HashMap<>();

    @JsonAnySetter
    public void addExtraFields(String key, String value){
        extraFields.put(key, value);
    }

}
