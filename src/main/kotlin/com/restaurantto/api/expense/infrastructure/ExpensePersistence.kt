package com.restaurantto.api.expense.infrastructure

import com.restaurantto.api.expense.application.ExpenseRepository
import com.restaurantto.api.expense.domain.Expense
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
@Table(name = "expenses")
class ExpenseJpaEntity(
    @Id val id: String,
    val amount: BigDecimal,
    val paymentDate: LocalDate,
    val category: String,
    val description: String,
)

interface SpringDataExpenseRepository : JpaRepository<ExpenseJpaEntity, String> {
    fun findAllByPaymentDateBetween(start: LocalDate, end: LocalDate): List<ExpenseJpaEntity>
}

@Component
class ExpenseRepositoryAdapter(
    private val springDataRepository: SpringDataExpenseRepository,
) : ExpenseRepository {

    override fun save(expense: Expense): Expense =
        springDataRepository.save(expense.toJpaEntity()).toDomain()

    override fun findById(id: EntityId): Expense? =
        springDataRepository.findById(id.value).orElse(null)?.toDomain()

    override fun findAllByIds(ids: List<EntityId>): List<Expense> =
        springDataRepository.findAllById(ids.map { it.value }).map { it.toDomain() }

    override fun findAll(pageRequest: PageRequest): PagedResult<Expense> {
        val page = springDataRepository.findAll(SpringPageRequest.of(pageRequest.page, pageRequest.size))
        return PagedResult(page.content.map { it.toDomain() }, page.number, page.size, page.totalElements)
    }

    override fun findAllByPaymentDateBetween(start: LocalDate, end: LocalDate): List<Expense> =
        springDataRepository.findAllByPaymentDateBetween(start, end).map { it.toDomain() }

    override fun deleteById(id: EntityId) = springDataRepository.deleteById(id.value)

    private fun Expense.toJpaEntity() = ExpenseJpaEntity(id.value, amount, paymentDate, category, description)
    private fun ExpenseJpaEntity.toDomain() = Expense(EntityId(id), amount, paymentDate, category, description)
}
