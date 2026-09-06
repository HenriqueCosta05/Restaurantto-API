package com.restaurantto.api.datasheetgroup.application

import com.restaurantto.api.datasheetgroup.domain.DataSheetGroup
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId

interface DataSheetGroupRepository {
    fun save(dataSheetGroup: DataSheetGroup): DataSheetGroup
    fun findById(id: EntityId): DataSheetGroup?
    fun findAllByIds(ids: List<EntityId>): List<DataSheetGroup>
    fun findAll(pageRequest: PageRequest): PagedResult<DataSheetGroup>
    fun deleteById(id: EntityId)
}
