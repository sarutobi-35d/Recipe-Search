import axios from "axios";

//CE FILE REND COMPRÉHENSIBLE LES ERREURS TECHNIQUE

export class ApiError extends Error {
    constructor(message, status){
        super(message)
        this.name = "ApiError";
        this.status = status;
    }
}

export function toApiError(error){

    if(axios.isAxiosError(error)){

        if(error.response){
            const message = error.response.data?.message ??
            "Une erreur est survenue. Veuillez réessayer.";

            return new ApiError(message, error.response.status);
        }

        if(error.code === "ECONNABORTED"){
            return new ApiError("Le serveur met trop de temps à répondre. Veuillez réessayer.", 0);
        }

        return new ApiError("Impossible de contacter le serveur. Vérifiez votre connexion.", 0);
    }

    return new ApiError("Une erreur inattendue est survenue.", 0);
}



