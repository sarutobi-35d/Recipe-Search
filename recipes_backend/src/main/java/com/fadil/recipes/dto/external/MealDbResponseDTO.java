package com.fadil.recipes.dto.external;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true) //EN CAS DE ADD D'UN NEW CHAMP PAR LE FOURNISSEUR, L'APP NE PLANTE PAS (ROBUSTESSE).
public class MealDbResponseDTO {

    private List<MealDbMealDTO> meals;
}
