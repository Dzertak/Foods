package com.kravchenko.apps.domain.model.product

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("multiple_choice")
data class MultipleChoiceOption(
    override val title: String,
    val choices: List<OptionItem>
) : ProductOption()
