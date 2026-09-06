package com.restaurantto.api.ingredient.infrastructure

import com.restaurantto.api.ingredient.application.IngredientRepository
import com.restaurantto.api.ingredient.domain.Ingredient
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
import org.springframework.data.domain.PageRequest as SpringPageRequest
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Component

@Entity
@Table(name = "ingredients")
class IngredientJpaEntity(
    @Id val id: String,
    val name: String,
    @ElementCollection
    @CollectionTable(name = "ingredient_supplier_ids", joinColumns = [JoinColumn(name = "ingredient_id")])
    @Column(name = "supplier_id")
    val supplierIds: List<String>,
    val price: BigDecimal,
    val unit: String,
    val quantity: String,
    val description: String,
    val isAnimalOrigin: Boolean,
    val sif: String,
)

interface SpringDataIngredientRepository : JpaRepository<IngredientJpaEntity, String>

@Component
class IngredientRepositoryAdapter(
    private val springDataRepository: SpringDataIngredientRepository,
) : IngredientRepository {

    override fun save(ingredient: Ingredient): Ingredient =
        springDataRepository.save(ingredient.toJpaEntity()).toDomain()

    override fun findById(id: EntityId): Ingredient? =
        springDataRepository.findById(id.value).orElse(null)?.toDomain()

    override fun findAllByIds(ids: List<EntityId>): List<Ingredient> =
        springDataRepository.findAllById(ids.map { it.value }).map { it.toDomain() }

    override fun findAll(pageRequest: PageRequest): PagedResult<Ingredient> {
        val page = springDataRepository.findAll(SpringPageRequest.of(pageRequest.page, pageRequest.size))
        return PagedResult(page.content.map { it.toDomain() }, page.number, page.size, page.totalElements)
    }

    override fun deleteById(id: EntityId) = springDataRepository.deleteById(id.value)

    private fun Ingredient.toJpaEntity() =
        IngredientJpaEntity(id.value, name, supplierIds, price, unit, quantity, description, isAnimalOrigin, sif)

    private fun IngredientJpaEntity.toDomain() =
        Ingredient(EntityId(id), name, supplierIds, price, unit, quantity, description, isAnimalOrigin, sif)
}
