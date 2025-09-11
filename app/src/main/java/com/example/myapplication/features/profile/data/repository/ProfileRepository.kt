package com.example.myapplication.features.profile.data.repository

import com.example.myapplication.features.profile.domain.model.ProfileModel
import com.example.myapplication.features.profile.domain.repository.IProfileRepository

class ProfileRepository: IProfileRepository {
    override fun fetchData(): Result<ProfileModel> {
        return Result.success(
            ProfileModel(
                name = "Santiago Saavedra",
                email = "santiago.saavedra@ucb.edu.bo",
                cellphone = "+591 69503355",
                pathUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQTHS7Lcwo94SkWRIRDEh7sf393vFPfQLnsAQ&s",
                summary = "Estudiante de Universidad Catolica Boliviana"
            )
        )
    }
}