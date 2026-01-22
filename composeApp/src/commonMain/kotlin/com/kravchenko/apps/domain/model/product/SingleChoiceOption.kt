package com.kravchenko.apps.domain.model.product

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("single_choice")
data class SingleChoiceOption(
    override val title: String,
    val choices: List<OptionItem>
) : ProductOption()
