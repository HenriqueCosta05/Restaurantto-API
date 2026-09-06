package com.restaurantto.api.datasheet.infrastructure

import com.restaurantto.api.datasheet.application.DataSheetRepository
import com.restaurantto.api.datasheet.domain.DataSheet
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId
import jakarta.persistence.CollectionTable
import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant
import org.springframework.data.domain.PageRequest as SpringPageRequest
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Component

@Entity
@Table(name = "data_sheets")
class DataSheetJpaEntity(
    @Id val id: String,
    val name: String,
    @ElementCollection
    @CollectionTable(name = "data_sheet_ingredient_ids", joinColumns = [JoinColumn(name = "data_sheet_id")])
    @Column(name = "ingredient_id")
    val ingredientIds: List<String>,
    val time: String,
    val yieldPerPortion: String,
    val finalCost: BigDecimal,
    val totalYields: String,
    val createdAt: Instant,
)

interface SpringDataDataSheetRepository : JpaRepository<DataSheetJpaEntity, String>

@Component
class DataSheetRepositoryAdapter(
    private val springDataRepository: SpringDataDataSheetRepository,
) : DataSheetRepository {

    override fun save(dataSheet: DataSheet): DataSheet =
        springDataRepository.save(dataSheet.toJpaEntity()).toDomain()

    override fun findById(id: EntityId): DataSheet? =
        springDataRepository.findById(id.value).orElse(null)?.toDomain()

    override fun findAllByIds(ids: List<EntityId>): List<DataSheet> =
        springDataRepository.findAllById(ids.map { it.value }).map { it.toDomain() }

    override fun findAll(pageRequest: PageRequest): PagedResult<DataSheet> {
        val page = springDataRepository.findAll(SpringPageRequest.of(pageRequest.page, pageRequest.size))
        return PagedResult(page.content.map { it.toDomain() }, page.number, page.size, page.totalElements)
    }

    override fun deleteById(id: EntityId) = springDataRepository.deleteById(id.value)

    private fun DataSheet.toJpaEntity() =
        DataSheetJpaEntity(id.value, name, ingredientIds, time, yieldPerPortion, finalCost, totalYields, createdAt)

    private fun DataSheetJpaEntity.toDomain() =
        DataSheet(EntityId(id), name, ingredientIds, time, yieldPerPortion, finalCost, totalYields, createdAt)
}
