package com.restaurantto.api.financegroup.infrastructure

import com.restaurantto.api.financegroup.application.FinanceGroupRepository
import com.restaurantto.api.financegroup.domain.FinanceGroup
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
import java.time.Instant
import org.springframework.data.domain.PageRequest as SpringPageRequest
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Component

@Entity
@Table(name = "finance_groups")
class FinanceGroupJpaEntity(
    @Id val id: String,
    val name: String,
    @ElementCollection
    @CollectionTable(name = "finance_group_revenue_ids", joinColumns = [JoinColumn(name = "finance_group_id")])
    @Column(name = "revenue_id")
    val revenueIds: List<String>,
    @ElementCollection
    @CollectionTable(name = "finance_group_expense_ids", joinColumns = [JoinColumn(name = "finance_group_id")])
    @Column(name = "expense_id")
    val expenseIds: List<String>,
    val createdAt: Instant,
)

interface SpringDataFinanceGroupRepository : JpaRepository<FinanceGroupJpaEntity, String>

@Component
class FinanceGroupRepositoryAdapter(
    private val springDataRepository: SpringDataFinanceGroupRepository,
) : FinanceGroupRepository {

    override fun save(financeGroup: FinanceGroup): FinanceGroup =
        springDataRepository.save(financeGroup.toJpaEntity()).toDomain()

    override fun findById(id: EntityId): FinanceGroup? =
        springDataRepository.findById(id.value).orElse(null)?.toDomain()

    override fun findAllByIds(ids: List<EntityId>): List<FinanceGroup> =
        springDataRepository.findAllById(ids.map { it.value }).map { it.toDomain() }

    override fun findAll(pageRequest: PageRequest): PagedResult<FinanceGroup> {
        val page = springDataRepository.findAll(SpringPageRequest.of(pageRequest.page, pageRequest.size))
        return PagedResult(page.content.map { it.toDomain() }, page.number, page.size, page.totalElements)
    }

    override fun deleteById(id: EntityId) = springDataRepository.deleteById(id.value)

    private fun FinanceGroup.toJpaEntity() =
        FinanceGroupJpaEntity(id.value, name, revenueIds, expenseIds, createdAt)

    private fun FinanceGroupJpaEntity.toDomain() =
        FinanceGroup(EntityId(id), name, revenueIds, expenseIds, createdAt)
}
