package com.restaurantto.api.datasheet.application

import com.restaurantto.api.datasheet.domain.DataSheet
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId

interface DataSheetRepository {
    fun save(dataSheet: DataSheet): DataSheet
    fun findById(id: EntityId): DataSheet?
    fun findAllByIds(ids: List<EntityId>): List<DataSheet>
    fun findAll(pageRequest: PageRequest): PagedResult<DataSheet>
    fun deleteById(id: EntityId)
}
