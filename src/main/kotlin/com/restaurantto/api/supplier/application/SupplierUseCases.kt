package com.restaurantto.api.supplier.application

import com.restaurantto.api.shared.application.IdGenerator
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId
import com.restaurantto.api.shared.domain.EntityNotFoundException
import com.restaurantto.api.supplier.domain.Supplier
import org.springframework.stereotype.Service

data class CreateSupplierInput(val name: String, val cnpj: String, val contact: String, val phone: String)
data class UpdateSupplierInput(val id: String, val name: String, val cnpj: String, val contact: String, val phone: String)
data class SupplierOutput(val id: String, val name: String, val cnpj: String, val contact: String, val phone: String)

private fun Supplier.toOutput() = SupplierOutput(id = id.value, name = name, cnpj = cnpj, contact = contact, phone = phone)

@Service
class CreateSupplierUseCase(private val repository: SupplierRepository, private val idGenerator: IdGenerator) {
    fun execute(input: CreateSupplierInput): SupplierOutput {
        val supplier = Supplier(
            id = EntityId(idGenerator.next()),
            name = input.name,
            cnpj = input.cnpj,
            contact = input.contact,
            phone = input.phone,
        )
        return repository.save(supplier).toOutput()
    }
}

@Service
class GetSupplierUseCase(private val repository: SupplierRepository) {
    fun execute(id: String): SupplierOutput =
        (repository.findById(EntityId(id)) ?: throw EntityNotFoundException("Supplier", id)).toOutput()
}

@Service
class ListSuppliersUseCase(private val repository: SupplierRepository) {
    fun execute(pageRequest: PageRequest): PagedResult<SupplierOutput> {
        val result = repository.findAll(pageRequest)
        return PagedResult(result.content.map { it.toOutput() }, result.page, result.size, result.totalElements)
    }
}

@Service
class UpdateSupplierUseCase(private val repository: SupplierRepository) {
    fun execute(input: UpdateSupplierInput): SupplierOutput {
        repository.findById(EntityId(input.id)) ?: throw EntityNotFoundException("Supplier", input.id)
        val updated = Supplier(EntityId(input.id), input.name, input.cnpj, input.contact, input.phone)
        return repository.save(updated).toOutput()
    }
}

@Service
class DeleteSupplierUseCase(private val repository: SupplierRepository) {
    fun execute(id: String) {
        repository.findById(EntityId(id)) ?: throw EntityNotFoundException("Supplier", id)
        repository.deleteById(EntityId(id))
    }
}
