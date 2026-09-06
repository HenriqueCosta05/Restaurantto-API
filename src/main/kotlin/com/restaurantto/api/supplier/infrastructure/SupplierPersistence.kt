package com.restaurantto.api.supplier.infrastructure

import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId
import com.restaurantto.api.supplier.application.SupplierRepository
import com.restaurantto.api.supplier.domain.Supplier
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import org.springframework.data.domain.PageRequest as SpringPageRequest
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Component

@Entity
@Table(name = "suppliers")
class SupplierJpaEntity(
    @Id val id: String,
    val name: String,
    val cnpj: String,
    val contact: String,
    val phone: String,
)

interface SpringDataSupplierRepository : JpaRepository<SupplierJpaEntity, String>

@Component
class SupplierRepositoryAdapter(
    private val springDataRepository: SpringDataSupplierRepository,
) : SupplierRepository {

    override fun save(supplier: Supplier): Supplier =
        springDataRepository.save(supplier.toJpaEntity()).toDomain()

    override fun findById(id: EntityId): Supplier? =
        springDataRepository.findById(id.value).orElse(null)?.toDomain()

    override fun findAllByIds(ids: List<EntityId>): List<Supplier> =
        springDataRepository.findAllById(ids.map { it.value }).map { it.toDomain() }

    override fun findAll(pageRequest: PageRequest): PagedResult<Supplier> {
        val page = springDataRepository.findAll(SpringPageRequest.of(pageRequest.page, pageRequest.size))
        return PagedResult(page.content.map { it.toDomain() }, page.number, page.size, page.totalElements)
    }

    override fun deleteById(id: EntityId) = springDataRepository.deleteById(id.value)

    private fun Supplier.toJpaEntity() = SupplierJpaEntity(id.value, name, cnpj, contact, phone)
    private fun SupplierJpaEntity.toDomain() = Supplier(EntityId(id), name, cnpj, contact, phone)
}
