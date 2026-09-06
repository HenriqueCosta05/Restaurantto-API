package com.restaurantto.api.datasheetgroup.infrastructure

import com.restaurantto.api.datasheetgroup.application.DataSheetGroupRepository
import com.restaurantto.api.datasheetgroup.domain.DataSheetGroup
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
import org.springframework.data.domain.PageRequest as SpringPageRequest
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Component

@Entity
@Table(name = "data_sheet_groups")
class DataSheetGroupJpaEntity(
    @Id val id: String,
    val name: String,
    @ElementCollection
    @CollectionTable(name = "data_sheet_group_datasheet_ids", joinColumns = [JoinColumn(name = "data_sheet_group_id")])
    @Column(name = "datasheet_id")
    val datasheetIds: List<String>,
)

interface SpringDataDataSheetGroupRepository : JpaRepository<DataSheetGroupJpaEntity, String>

@Component
class DataSheetGroupRepositoryAdapter(
    private val springDataRepository: SpringDataDataSheetGroupRepository,
) : DataSheetGroupRepository {

    override fun save(dataSheetGroup: DataSheetGroup): DataSheetGroup =
        springDataRepository.save(dataSheetGroup.toJpaEntity()).toDomain()

    override fun findById(id: EntityId): DataSheetGroup? =
        springDataRepository.findById(id.value).orElse(null)?.toDomain()

    override fun findAllByIds(ids: List<EntityId>): List<DataSheetGroup> =
        springDataRepository.findAllById(ids.map { it.value }).map { it.toDomain() }

    override fun findAll(pageRequest: PageRequest): PagedResult<DataSheetGroup> {
        val page = springDataRepository.findAll(SpringPageRequest.of(pageRequest.page, pageRequest.size))
        return PagedResult(page.content.map { it.toDomain() }, page.number, page.size, page.totalElements)
    }

    override fun deleteById(id: EntityId) = springDataRepository.deleteById(id.value)

    private fun DataSheetGroup.toJpaEntity() = DataSheetGroupJpaEntity(id.value, name, datasheetIds)
    private fun DataSheetGroupJpaEntity.toDomain() = DataSheetGroup(EntityId(id), name, datasheetIds)
}
