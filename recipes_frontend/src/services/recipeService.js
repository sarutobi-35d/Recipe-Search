import { get } from "../api/apiClient";

const RECIPES_ENDPOINT = "/recipes";

export function searchByName(name) {
  return get(`${RECIPES_ENDPOINT}/search/by-name`, { name });
}

export function searchByIngredient(ingredient) {
  return get(`${RECIPES_ENDPOINT}/search/by-ingredient`, { ingredient });
}

export function getRecipeDetails(id) {
  return get(`${RECIPES_ENDPOINT}/${encodeURIComponent(id)}`);
}