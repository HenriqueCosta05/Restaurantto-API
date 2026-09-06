package com.restaurantto.api.revenue.infrastructure

import com.restaurantto.api.revenue.application.RevenueRepository
import com.restaurantto.api.revenue.domain.Revenue
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDate
import org.springframework.data.domain.PageRequest as SpringPageRequest
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Component

@Entity
@Table(name = "revenues")
class RevenueJpaEntity(
    @Id val id: String,
    val amount: BigDecimal,
    val paymentDate: LocalDate,
)

interface SpringDataRevenueRepository : JpaRepository<RevenueJpaEntity, String> {
    fun findAllByPaymentDateBetween(start: LocalDate, end: LocalDate): List<RevenueJpaEntity>
}

@Component
class RevenueRepositoryAdapter(
    private val springDataRepository: SpringDataRevenueRepository,
) : RevenueRepository {

    override fun save(revenue: Revenue): Revenue =
        springDataRepository.save(revenue.toJpaEntity()).toDomain()

    override fun findById(id: EntityId): Revenue? =
        springDataRepository.findById(id.value).orElse(null)?.toDomain()

    override fun findAllByIds(ids: List<EntityId>): List<Revenue> =
        springDataRepository.findAllById(ids.map { it.value }).map { it.toDomain() }

    override fun findAll(pageRequest: PageRequest): PagedResult<Revenue> {
        val page = springDataRepository.findAll(SpringPageRequest.of(pageRequest.page, pageRequest.size))
        return PagedResult(page.content.map { it.toDomain() }, page.number, page.size, page.totalElements)
    }

    override fun findAllByPaymentDateBetween(start: LocalDate, end: LocalDate): List<Revenue> =
        springDataRepository.findAllByPaymentDateBetween(start, end).map { it.toDomain() }

    override fun deleteById(id: EntityId) = springDataRepository.deleteById(id.value)

    private fun Revenue.toJpaEntity() = RevenueJpaEntity(id.value, amount, paymentDate)
    private fun RevenueJpaEntity.toDomain() = Revenue(EntityId(id), amount, paymentDate)
}
