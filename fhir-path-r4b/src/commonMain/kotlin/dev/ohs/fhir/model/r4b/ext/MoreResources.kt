/*
 * Copyright 2026 Open Health Stack Foundation
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.ohs.fhir.model.r4b.ext

import dev.ohs.fhir.fhirpath.types.FhirR4BResourceType
import dev.ohs.fhir.fhirpath.types.FhirR4BType
import dev.ohs.fhir.model.r4b.Account
import dev.ohs.fhir.model.r4b.ActivityDefinition
import dev.ohs.fhir.model.r4b.AdministrableProductDefinition
import dev.ohs.fhir.model.r4b.AdverseEvent
import dev.ohs.fhir.model.r4b.AllergyIntolerance
import dev.ohs.fhir.model.r4b.Appointment
import dev.ohs.fhir.model.r4b.AppointmentResponse
import dev.ohs.fhir.model.r4b.AuditEvent
import dev.ohs.fhir.model.r4b.Basic
import dev.ohs.fhir.model.r4b.Binary
import dev.ohs.fhir.model.r4b.BiologicallyDerivedProduct
import dev.ohs.fhir.model.r4b.BodyStructure
import dev.ohs.fhir.model.r4b.Bundle
import dev.ohs.fhir.model.r4b.CapabilityStatement
import dev.ohs.fhir.model.r4b.CarePlan
import dev.ohs.fhir.model.r4b.CareTeam
import dev.ohs.fhir.model.r4b.CatalogEntry
import dev.ohs.fhir.model.r4b.ChargeItem
import dev.ohs.fhir.model.r4b.ChargeItemDefinition
import dev.ohs.fhir.model.r4b.Citation
import dev.ohs.fhir.model.r4b.Claim
import dev.ohs.fhir.model.r4b.ClaimResponse
import dev.ohs.fhir.model.r4b.ClinicalImpression
import dev.ohs.fhir.model.r4b.ClinicalUseDefinition
import dev.ohs.fhir.model.r4b.CodeSystem
import dev.ohs.fhir.model.r4b.Communication
import dev.ohs.fhir.model.r4b.CommunicationRequest
import dev.ohs.fhir.model.r4b.CompartmentDefinition
import dev.ohs.fhir.model.r4b.Composition
import dev.ohs.fhir.model.r4b.ConceptMap
import dev.ohs.fhir.model.r4b.Condition
import dev.ohs.fhir.model.r4b.Consent
import dev.ohs.fhir.model.r4b.Contract
import dev.ohs.fhir.model.r4b.Coverage
import dev.ohs.fhir.model.r4b.CoverageEligibilityRequest
import dev.ohs.fhir.model.r4b.CoverageEligibilityResponse
import dev.ohs.fhir.model.r4b.DetectedIssue
import dev.ohs.fhir.model.r4b.Device
import dev.ohs.fhir.model.r4b.DeviceDefinition
import dev.ohs.fhir.model.r4b.DeviceMetric
import dev.ohs.fhir.model.r4b.DeviceRequest
import dev.ohs.fhir.model.r4b.DeviceUseStatement
import dev.ohs.fhir.model.r4b.DiagnosticReport
import dev.ohs.fhir.model.r4b.DocumentManifest
import dev.ohs.fhir.model.r4b.DocumentReference
import dev.ohs.fhir.model.r4b.Encounter
import dev.ohs.fhir.model.r4b.Endpoint
import dev.ohs.fhir.model.r4b.EnrollmentRequest
import dev.ohs.fhir.model.r4b.EnrollmentResponse
import dev.ohs.fhir.model.r4b.EpisodeOfCare
import dev.ohs.fhir.model.r4b.EventDefinition
import dev.ohs.fhir.model.r4b.Evidence
import dev.ohs.fhir.model.r4b.EvidenceReport
import dev.ohs.fhir.model.r4b.EvidenceVariable
import dev.ohs.fhir.model.r4b.ExampleScenario
import dev.ohs.fhir.model.r4b.ExplanationOfBenefit
import dev.ohs.fhir.model.r4b.FamilyMemberHistory
import dev.ohs.fhir.model.r4b.Flag
import dev.ohs.fhir.model.r4b.Goal
import dev.ohs.fhir.model.r4b.GraphDefinition
import dev.ohs.fhir.model.r4b.Group
import dev.ohs.fhir.model.r4b.GuidanceResponse
import dev.ohs.fhir.model.r4b.HealthcareService
import dev.ohs.fhir.model.r4b.ImagingStudy
import dev.ohs.fhir.model.r4b.Immunization
import dev.ohs.fhir.model.r4b.ImmunizationEvaluation
import dev.ohs.fhir.model.r4b.ImmunizationRecommendation
import dev.ohs.fhir.model.r4b.ImplementationGuide
import dev.ohs.fhir.model.r4b.Ingredient
import dev.ohs.fhir.model.r4b.InsurancePlan
import dev.ohs.fhir.model.r4b.Invoice
import dev.ohs.fhir.model.r4b.Library
import dev.ohs.fhir.model.r4b.Linkage
import dev.ohs.fhir.model.r4b.List as R4bList
import dev.ohs.fhir.model.r4b.Location
import dev.ohs.fhir.model.r4b.ManufacturedItemDefinition
import dev.ohs.fhir.model.r4b.Measure
import dev.ohs.fhir.model.r4b.MeasureReport
import dev.ohs.fhir.model.r4b.Media
import dev.ohs.fhir.model.r4b.Medication
import dev.ohs.fhir.model.r4b.MedicationAdministration
import dev.ohs.fhir.model.r4b.MedicationDispense
import dev.ohs.fhir.model.r4b.MedicationKnowledge
import dev.ohs.fhir.model.r4b.MedicationRequest
import dev.ohs.fhir.model.r4b.MedicationStatement
import dev.ohs.fhir.model.r4b.MedicinalProductDefinition
import dev.ohs.fhir.model.r4b.MessageDefinition
import dev.ohs.fhir.model.r4b.MessageHeader
import dev.ohs.fhir.model.r4b.MolecularSequence
import dev.ohs.fhir.model.r4b.NamingSystem
import dev.ohs.fhir.model.r4b.NutritionOrder
import dev.ohs.fhir.model.r4b.NutritionProduct
import dev.ohs.fhir.model.r4b.Observation
import dev.ohs.fhir.model.r4b.ObservationDefinition
import dev.ohs.fhir.model.r4b.OperationDefinition
import dev.ohs.fhir.model.r4b.OperationOutcome
import dev.ohs.fhir.model.r4b.Organization
import dev.ohs.fhir.model.r4b.OrganizationAffiliation
import dev.ohs.fhir.model.r4b.PackagedProductDefinition
import dev.ohs.fhir.model.r4b.Parameters
import dev.ohs.fhir.model.r4b.Patient
import dev.ohs.fhir.model.r4b.PaymentNotice
import dev.ohs.fhir.model.r4b.PaymentReconciliation
import dev.ohs.fhir.model.r4b.Person
import dev.ohs.fhir.model.r4b.PlanDefinition
import dev.ohs.fhir.model.r4b.Practitioner
import dev.ohs.fhir.model.r4b.PractitionerRole
import dev.ohs.fhir.model.r4b.Procedure
import dev.ohs.fhir.model.r4b.Provenance
import dev.ohs.fhir.model.r4b.Questionnaire
import dev.ohs.fhir.model.r4b.QuestionnaireResponse
import dev.ohs.fhir.model.r4b.RegulatedAuthorization
import dev.ohs.fhir.model.r4b.RelatedPerson
import dev.ohs.fhir.model.r4b.RequestGroup
import dev.ohs.fhir.model.r4b.ResearchDefinition
import dev.ohs.fhir.model.r4b.ResearchElementDefinition
import dev.ohs.fhir.model.r4b.ResearchStudy
import dev.ohs.fhir.model.r4b.ResearchSubject
import dev.ohs.fhir.model.r4b.Resource
import dev.ohs.fhir.model.r4b.RiskAssessment
import dev.ohs.fhir.model.r4b.Schedule
import dev.ohs.fhir.model.r4b.SearchParameter
import dev.ohs.fhir.model.r4b.ServiceRequest
import dev.ohs.fhir.model.r4b.Slot
import dev.ohs.fhir.model.r4b.Specimen
import dev.ohs.fhir.model.r4b.SpecimenDefinition
import dev.ohs.fhir.model.r4b.StructureDefinition
import dev.ohs.fhir.model.r4b.StructureMap
import dev.ohs.fhir.model.r4b.Subscription
import dev.ohs.fhir.model.r4b.SubscriptionStatus
import dev.ohs.fhir.model.r4b.SubscriptionTopic
import dev.ohs.fhir.model.r4b.Substance
import dev.ohs.fhir.model.r4b.SubstanceDefinition
import dev.ohs.fhir.model.r4b.SupplyDelivery
import dev.ohs.fhir.model.r4b.SupplyRequest
import dev.ohs.fhir.model.r4b.Task
import dev.ohs.fhir.model.r4b.TerminologyCapabilities
import dev.ohs.fhir.model.r4b.TestReport
import dev.ohs.fhir.model.r4b.TestScript
import dev.ohs.fhir.model.r4b.ValueSet
import dev.ohs.fhir.model.r4b.VerificationResult
import dev.ohs.fhir.model.r4b.VisionPrescription
import dev.ohs.fhir.model.r4b.terminologies.ResourceType
import kotlin.Any
import kotlin.Boolean
import kotlin.String
import kotlin.collections.List as CollectionsList

internal fun Resource.getFhirType(): FhirR4BType? =
  when (this) {
    is Account -> FhirR4BResourceType(ResourceType.Account)
    is ActivityDefinition -> FhirR4BResourceType(ResourceType.ActivityDefinition)
    is AdministrableProductDefinition ->
      FhirR4BResourceType(ResourceType.AdministrableProductDefinition)
    is AdverseEvent -> FhirR4BResourceType(ResourceType.AdverseEvent)
    is AllergyIntolerance -> FhirR4BResourceType(ResourceType.AllergyIntolerance)
    is Appointment -> FhirR4BResourceType(ResourceType.Appointment)
    is AppointmentResponse -> FhirR4BResourceType(ResourceType.AppointmentResponse)
    is AuditEvent -> FhirR4BResourceType(ResourceType.AuditEvent)
    is Basic -> FhirR4BResourceType(ResourceType.Basic)
    is Binary -> FhirR4BResourceType(ResourceType.Binary)
    is BiologicallyDerivedProduct -> FhirR4BResourceType(ResourceType.BiologicallyDerivedProduct)
    is BodyStructure -> FhirR4BResourceType(ResourceType.BodyStructure)
    is Bundle -> FhirR4BResourceType(ResourceType.Bundle)
    is CapabilityStatement -> FhirR4BResourceType(ResourceType.CapabilityStatement)
    is CarePlan -> FhirR4BResourceType(ResourceType.CarePlan)
    is CareTeam -> FhirR4BResourceType(ResourceType.CareTeam)
    is CatalogEntry -> FhirR4BResourceType(ResourceType.CatalogEntry)
    is ChargeItem -> FhirR4BResourceType(ResourceType.ChargeItem)
    is ChargeItemDefinition -> FhirR4BResourceType(ResourceType.ChargeItemDefinition)
    is Citation -> FhirR4BResourceType(ResourceType.Citation)
    is Claim -> FhirR4BResourceType(ResourceType.Claim)
    is ClaimResponse -> FhirR4BResourceType(ResourceType.ClaimResponse)
    is ClinicalImpression -> FhirR4BResourceType(ResourceType.ClinicalImpression)
    is ClinicalUseDefinition -> FhirR4BResourceType(ResourceType.ClinicalUseDefinition)
    is CodeSystem -> FhirR4BResourceType(ResourceType.CodeSystem)
    is Communication -> FhirR4BResourceType(ResourceType.Communication)
    is CommunicationRequest -> FhirR4BResourceType(ResourceType.CommunicationRequest)
    is CompartmentDefinition -> FhirR4BResourceType(ResourceType.CompartmentDefinition)
    is Composition -> FhirR4BResourceType(ResourceType.Composition)
    is ConceptMap -> FhirR4BResourceType(ResourceType.ConceptMap)
    is Condition -> FhirR4BResourceType(ResourceType.Condition)
    is Consent -> FhirR4BResourceType(ResourceType.Consent)
    is Contract -> FhirR4BResourceType(ResourceType.Contract)
    is Coverage -> FhirR4BResourceType(ResourceType.Coverage)
    is CoverageEligibilityRequest -> FhirR4BResourceType(ResourceType.CoverageEligibilityRequest)
    is CoverageEligibilityResponse -> FhirR4BResourceType(ResourceType.CoverageEligibilityResponse)
    is DetectedIssue -> FhirR4BResourceType(ResourceType.DetectedIssue)
    is Device -> FhirR4BResourceType(ResourceType.Device)
    is DeviceDefinition -> FhirR4BResourceType(ResourceType.DeviceDefinition)
    is DeviceMetric -> FhirR4BResourceType(ResourceType.DeviceMetric)
    is DeviceRequest -> FhirR4BResourceType(ResourceType.DeviceRequest)
    is DeviceUseStatement -> FhirR4BResourceType(ResourceType.DeviceUseStatement)
    is DiagnosticReport -> FhirR4BResourceType(ResourceType.DiagnosticReport)
    is DocumentManifest -> FhirR4BResourceType(ResourceType.DocumentManifest)
    is DocumentReference -> FhirR4BResourceType(ResourceType.DocumentReference)
    is Encounter -> FhirR4BResourceType(ResourceType.Encounter)
    is Endpoint -> FhirR4BResourceType(ResourceType.Endpoint)
    is EnrollmentRequest -> FhirR4BResourceType(ResourceType.EnrollmentRequest)
    is EnrollmentResponse -> FhirR4BResourceType(ResourceType.EnrollmentResponse)
    is EpisodeOfCare -> FhirR4BResourceType(ResourceType.EpisodeOfCare)
    is EventDefinition -> FhirR4BResourceType(ResourceType.EventDefinition)
    is Evidence -> FhirR4BResourceType(ResourceType.Evidence)
    is EvidenceReport -> FhirR4BResourceType(ResourceType.EvidenceReport)
    is EvidenceVariable -> FhirR4BResourceType(ResourceType.EvidenceVariable)
    is ExampleScenario -> FhirR4BResourceType(ResourceType.ExampleScenario)
    is ExplanationOfBenefit -> FhirR4BResourceType(ResourceType.ExplanationOfBenefit)
    is FamilyMemberHistory -> FhirR4BResourceType(ResourceType.FamilyMemberHistory)
    is Flag -> FhirR4BResourceType(ResourceType.Flag)
    is Goal -> FhirR4BResourceType(ResourceType.Goal)
    is GraphDefinition -> FhirR4BResourceType(ResourceType.GraphDefinition)
    is Group -> FhirR4BResourceType(ResourceType.Group)
    is GuidanceResponse -> FhirR4BResourceType(ResourceType.GuidanceResponse)
    is HealthcareService -> FhirR4BResourceType(ResourceType.HealthcareService)
    is ImagingStudy -> FhirR4BResourceType(ResourceType.ImagingStudy)
    is Immunization -> FhirR4BResourceType(ResourceType.Immunization)
    is ImmunizationEvaluation -> FhirR4BResourceType(ResourceType.ImmunizationEvaluation)
    is ImmunizationRecommendation -> FhirR4BResourceType(ResourceType.ImmunizationRecommendation)
    is ImplementationGuide -> FhirR4BResourceType(ResourceType.ImplementationGuide)
    is Ingredient -> FhirR4BResourceType(ResourceType.Ingredient)
    is InsurancePlan -> FhirR4BResourceType(ResourceType.InsurancePlan)
    is Invoice -> FhirR4BResourceType(ResourceType.Invoice)
    is Library -> FhirR4BResourceType(ResourceType.Library)
    is Linkage -> FhirR4BResourceType(ResourceType.Linkage)
    is R4bList -> FhirR4BResourceType(ResourceType.List)
    is Location -> FhirR4BResourceType(ResourceType.Location)
    is ManufacturedItemDefinition -> FhirR4BResourceType(ResourceType.ManufacturedItemDefinition)
    is Measure -> FhirR4BResourceType(ResourceType.Measure)
    is MeasureReport -> FhirR4BResourceType(ResourceType.MeasureReport)
    is Media -> FhirR4BResourceType(ResourceType.Media)
    is Medication -> FhirR4BResourceType(ResourceType.Medication)
    is MedicationAdministration -> FhirR4BResourceType(ResourceType.MedicationAdministration)
    is MedicationDispense -> FhirR4BResourceType(ResourceType.MedicationDispense)
    is MedicationKnowledge -> FhirR4BResourceType(ResourceType.MedicationKnowledge)
    is MedicationRequest -> FhirR4BResourceType(ResourceType.MedicationRequest)
    is MedicationStatement -> FhirR4BResourceType(ResourceType.MedicationStatement)
    is MedicinalProductDefinition -> FhirR4BResourceType(ResourceType.MedicinalProductDefinition)
    is MessageDefinition -> FhirR4BResourceType(ResourceType.MessageDefinition)
    is MessageHeader -> FhirR4BResourceType(ResourceType.MessageHeader)
    is MolecularSequence -> FhirR4BResourceType(ResourceType.MolecularSequence)
    is NamingSystem -> FhirR4BResourceType(ResourceType.NamingSystem)
    is NutritionOrder -> FhirR4BResourceType(ResourceType.NutritionOrder)
    is NutritionProduct -> FhirR4BResourceType(ResourceType.NutritionProduct)
    is Observation -> FhirR4BResourceType(ResourceType.Observation)
    is ObservationDefinition -> FhirR4BResourceType(ResourceType.ObservationDefinition)
    is OperationDefinition -> FhirR4BResourceType(ResourceType.OperationDefinition)
    is OperationOutcome -> FhirR4BResourceType(ResourceType.OperationOutcome)
    is Organization -> FhirR4BResourceType(ResourceType.Organization)
    is OrganizationAffiliation -> FhirR4BResourceType(ResourceType.OrganizationAffiliation)
    is PackagedProductDefinition -> FhirR4BResourceType(ResourceType.PackagedProductDefinition)
    is Parameters -> FhirR4BResourceType(ResourceType.Parameters)
    is Patient -> FhirR4BResourceType(ResourceType.Patient)
    is PaymentNotice -> FhirR4BResourceType(ResourceType.PaymentNotice)
    is PaymentReconciliation -> FhirR4BResourceType(ResourceType.PaymentReconciliation)
    is Person -> FhirR4BResourceType(ResourceType.Person)
    is PlanDefinition -> FhirR4BResourceType(ResourceType.PlanDefinition)
    is Practitioner -> FhirR4BResourceType(ResourceType.Practitioner)
    is PractitionerRole -> FhirR4BResourceType(ResourceType.PractitionerRole)
    is Procedure -> FhirR4BResourceType(ResourceType.Procedure)
    is Provenance -> FhirR4BResourceType(ResourceType.Provenance)
    is Questionnaire -> FhirR4BResourceType(ResourceType.Questionnaire)
    is QuestionnaireResponse -> FhirR4BResourceType(ResourceType.QuestionnaireResponse)
    is RegulatedAuthorization -> FhirR4BResourceType(ResourceType.RegulatedAuthorization)
    is RelatedPerson -> FhirR4BResourceType(ResourceType.RelatedPerson)
    is RequestGroup -> FhirR4BResourceType(ResourceType.RequestGroup)
    is ResearchDefinition -> FhirR4BResourceType(ResourceType.ResearchDefinition)
    is ResearchElementDefinition -> FhirR4BResourceType(ResourceType.ResearchElementDefinition)
    is ResearchStudy -> FhirR4BResourceType(ResourceType.ResearchStudy)
    is ResearchSubject -> FhirR4BResourceType(ResourceType.ResearchSubject)
    is RiskAssessment -> FhirR4BResourceType(ResourceType.RiskAssessment)
    is Schedule -> FhirR4BResourceType(ResourceType.Schedule)
    is SearchParameter -> FhirR4BResourceType(ResourceType.SearchParameter)
    is ServiceRequest -> FhirR4BResourceType(ResourceType.ServiceRequest)
    is Slot -> FhirR4BResourceType(ResourceType.Slot)
    is Specimen -> FhirR4BResourceType(ResourceType.Specimen)
    is SpecimenDefinition -> FhirR4BResourceType(ResourceType.SpecimenDefinition)
    is StructureDefinition -> FhirR4BResourceType(ResourceType.StructureDefinition)
    is StructureMap -> FhirR4BResourceType(ResourceType.StructureMap)
    is Subscription -> FhirR4BResourceType(ResourceType.Subscription)
    is SubscriptionStatus -> FhirR4BResourceType(ResourceType.SubscriptionStatus)
    is SubscriptionTopic -> FhirR4BResourceType(ResourceType.SubscriptionTopic)
    is Substance -> FhirR4BResourceType(ResourceType.Substance)
    is SubstanceDefinition -> FhirR4BResourceType(ResourceType.SubstanceDefinition)
    is SupplyDelivery -> FhirR4BResourceType(ResourceType.SupplyDelivery)
    is SupplyRequest -> FhirR4BResourceType(ResourceType.SupplyRequest)
    is Task -> FhirR4BResourceType(ResourceType.Task)
    is TerminologyCapabilities -> FhirR4BResourceType(ResourceType.TerminologyCapabilities)
    is TestReport -> FhirR4BResourceType(ResourceType.TestReport)
    is TestScript -> FhirR4BResourceType(ResourceType.TestScript)
    is ValueSet -> FhirR4BResourceType(ResourceType.ValueSet)
    is VerificationResult -> FhirR4BResourceType(ResourceType.VerificationResult)
    is VisionPrescription -> FhirR4BResourceType(ResourceType.VisionPrescription)
    else -> null
  }

