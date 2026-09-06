package com.restaurantto.api.prospection.infrastructure

import com.restaurantto.api.prospection.application.ProspectionRepository
import com.restaurantto.api.prospection.domain.Prospection
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.Email
import com.restaurantto.api.shared.domain.EntityId
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant
import org.springframework.data.domain.PageRequest as SpringPageRequest
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Component

@Entity
@Table(name = "prospections")
class ProspectionJpaEntity(
    @Id val id: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val enterprise: String?,
    val message: String?,
    val createdAt: Instant,
)

interface SpringDataProspectionRepository : JpaRepository<ProspectionJpaEntity, String>

@Component
class ProspectionRepositoryAdapter(
    private val springDataRepository: SpringDataProspectionRepository,
) : ProspectionRepository {

    override fun save(prospection: Prospection): Prospection =
        springDataRepository.save(prospection.toJpaEntity()).toDomain()

    override fun findAll(pageRequest: PageRequest): PagedResult<Prospection> {
        val page = springDataRepository.findAll(SpringPageRequest.of(pageRequest.page, pageRequest.size))
        return PagedResult(page.content.map { it.toDomain() }, page.number, page.size, page.totalElements)
    }

    private fun Prospection.toJpaEntity() =
        ProspectionJpaEntity(id.value, fullName, email.value, phone, enterprise, message, createdAt)

    private fun ProspectionJpaEntity.toDomain() =
        Prospection(EntityId(id), fullName, Email(email), phone, enterprise, message, createdAt)
}
