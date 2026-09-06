package com.restaurantto.api.supplier.application

import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId
import com.restaurantto.api.supplier.domain.Supplier

interface SupplierRepository {
    fun save(supplier: Supplier): Supplier
    fun findById(id: EntityId): Supplier?
    fun findAllByIds(ids: List<EntityId>): List<Supplier>
    fun findAll(pageRequest: PageRequest): PagedResult<Supplier>
    fun deleteById(id: EntityId)
}
