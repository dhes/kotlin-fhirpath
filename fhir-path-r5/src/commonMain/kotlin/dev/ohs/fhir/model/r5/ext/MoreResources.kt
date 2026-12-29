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

package dev.ohs.fhir.model.r5.ext

import dev.ohs.fhir.fhirpath.types.FhirR5ResourceType
import dev.ohs.fhir.fhirpath.types.FhirR5Type
import dev.ohs.fhir.model.r5.Account
import dev.ohs.fhir.model.r5.ActivityDefinition
import dev.ohs.fhir.model.r5.ActorDefinition
import dev.ohs.fhir.model.r5.AdministrableProductDefinition
import dev.ohs.fhir.model.r5.AdverseEvent
import dev.ohs.fhir.model.r5.AllergyIntolerance
import dev.ohs.fhir.model.r5.Appointment
import dev.ohs.fhir.model.r5.AppointmentResponse
import dev.ohs.fhir.model.r5.ArtifactAssessment
import dev.ohs.fhir.model.r5.AuditEvent
import dev.ohs.fhir.model.r5.Basic
import dev.ohs.fhir.model.r5.Binary
import dev.ohs.fhir.model.r5.BiologicallyDerivedProduct
import dev.ohs.fhir.model.r5.BiologicallyDerivedProductDispense
import dev.ohs.fhir.model.r5.BodyStructure
import dev.ohs.fhir.model.r5.Bundle
import dev.ohs.fhir.model.r5.CapabilityStatement
import dev.ohs.fhir.model.r5.CarePlan
import dev.ohs.fhir.model.r5.CareTeam
import dev.ohs.fhir.model.r5.ChargeItem
import dev.ohs.fhir.model.r5.ChargeItemDefinition
import dev.ohs.fhir.model.r5.Citation
import dev.ohs.fhir.model.r5.Claim
import dev.ohs.fhir.model.r5.ClaimResponse
import dev.ohs.fhir.model.r5.ClinicalImpression
import dev.ohs.fhir.model.r5.ClinicalUseDefinition
import dev.ohs.fhir.model.r5.CodeSystem
import dev.ohs.fhir.model.r5.Communication
import dev.ohs.fhir.model.r5.CommunicationRequest
import dev.ohs.fhir.model.r5.CompartmentDefinition
import dev.ohs.fhir.model.r5.Composition
import dev.ohs.fhir.model.r5.ConceptMap
import dev.ohs.fhir.model.r5.Condition
import dev.ohs.fhir.model.r5.ConditionDefinition
import dev.ohs.fhir.model.r5.Consent
import dev.ohs.fhir.model.r5.Contract
import dev.ohs.fhir.model.r5.Coverage
import dev.ohs.fhir.model.r5.CoverageEligibilityRequest
import dev.ohs.fhir.model.r5.CoverageEligibilityResponse
import dev.ohs.fhir.model.r5.DetectedIssue
import dev.ohs.fhir.model.r5.Device
import dev.ohs.fhir.model.r5.DeviceAssociation
import dev.ohs.fhir.model.r5.DeviceDefinition
import dev.ohs.fhir.model.r5.DeviceDispense
import dev.ohs.fhir.model.r5.DeviceMetric
import dev.ohs.fhir.model.r5.DeviceRequest
import dev.ohs.fhir.model.r5.DeviceUsage
import dev.ohs.fhir.model.r5.DiagnosticReport
import dev.ohs.fhir.model.r5.DocumentReference
import dev.ohs.fhir.model.r5.Encounter
import dev.ohs.fhir.model.r5.EncounterHistory
import dev.ohs.fhir.model.r5.Endpoint
import dev.ohs.fhir.model.r5.EnrollmentRequest
import dev.ohs.fhir.model.r5.EnrollmentResponse
import dev.ohs.fhir.model.r5.EpisodeOfCare
import dev.ohs.fhir.model.r5.EventDefinition
import dev.ohs.fhir.model.r5.Evidence
import dev.ohs.fhir.model.r5.EvidenceReport
import dev.ohs.fhir.model.r5.EvidenceVariable
import dev.ohs.fhir.model.r5.ExampleScenario
import dev.ohs.fhir.model.r5.ExplanationOfBenefit
import dev.ohs.fhir.model.r5.FamilyMemberHistory
import dev.ohs.fhir.model.r5.Flag
import dev.ohs.fhir.model.r5.FormularyItem
import dev.ohs.fhir.model.r5.GenomicStudy
import dev.ohs.fhir.model.r5.Goal
import dev.ohs.fhir.model.r5.GraphDefinition
import dev.ohs.fhir.model.r5.Group
import dev.ohs.fhir.model.r5.GuidanceResponse
import dev.ohs.fhir.model.r5.HealthcareService
import dev.ohs.fhir.model.r5.ImagingSelection
import dev.ohs.fhir.model.r5.ImagingStudy
import dev.ohs.fhir.model.r5.Immunization
import dev.ohs.fhir.model.r5.ImmunizationEvaluation
import dev.ohs.fhir.model.r5.ImmunizationRecommendation
import dev.ohs.fhir.model.r5.ImplementationGuide
import dev.ohs.fhir.model.r5.Ingredient
import dev.ohs.fhir.model.r5.InsurancePlan
import dev.ohs.fhir.model.r5.InventoryItem
import dev.ohs.fhir.model.r5.InventoryReport
import dev.ohs.fhir.model.r5.Invoice
import dev.ohs.fhir.model.r5.Library
import dev.ohs.fhir.model.r5.Linkage
import dev.ohs.fhir.model.r5.List as R5List
import dev.ohs.fhir.model.r5.Location
import dev.ohs.fhir.model.r5.ManufacturedItemDefinition
import dev.ohs.fhir.model.r5.Measure
import dev.ohs.fhir.model.r5.MeasureReport
import dev.ohs.fhir.model.r5.Medication
import dev.ohs.fhir.model.r5.MedicationAdministration
import dev.ohs.fhir.model.r5.MedicationDispense
import dev.ohs.fhir.model.r5.MedicationKnowledge
import dev.ohs.fhir.model.r5.MedicationRequest
import dev.ohs.fhir.model.r5.MedicationStatement
import dev.ohs.fhir.model.r5.MedicinalProductDefinition
import dev.ohs.fhir.model.r5.MessageDefinition
import dev.ohs.fhir.model.r5.MessageHeader
import dev.ohs.fhir.model.r5.MolecularSequence
import dev.ohs.fhir.model.r5.NamingSystem
import dev.ohs.fhir.model.r5.NutritionIntake
import dev.ohs.fhir.model.r5.NutritionOrder
import dev.ohs.fhir.model.r5.NutritionProduct
import dev.ohs.fhir.model.r5.Observation
import dev.ohs.fhir.model.r5.ObservationDefinition
import dev.ohs.fhir.model.r5.OperationDefinition
import dev.ohs.fhir.model.r5.OperationOutcome
import dev.ohs.fhir.model.r5.Organization
import dev.ohs.fhir.model.r5.OrganizationAffiliation
import dev.ohs.fhir.model.r5.PackagedProductDefinition
import dev.ohs.fhir.model.r5.Parameters
import dev.ohs.fhir.model.r5.Patient
import dev.ohs.fhir.model.r5.PaymentNotice
import dev.ohs.fhir.model.r5.PaymentReconciliation
import dev.ohs.fhir.model.r5.Permission
import dev.ohs.fhir.model.r5.Person
import dev.ohs.fhir.model.r5.PlanDefinition
import dev.ohs.fhir.model.r5.Practitioner
import dev.ohs.fhir.model.r5.PractitionerRole
import dev.ohs.fhir.model.r5.Procedure
import dev.ohs.fhir.model.r5.Provenance
import dev.ohs.fhir.model.r5.Questionnaire
import dev.ohs.fhir.model.r5.QuestionnaireResponse
import dev.ohs.fhir.model.r5.RegulatedAuthorization
import dev.ohs.fhir.model.r5.RelatedPerson
import dev.ohs.fhir.model.r5.RequestOrchestration
import dev.ohs.fhir.model.r5.Requirements
import dev.ohs.fhir.model.r5.ResearchStudy
import dev.ohs.fhir.model.r5.ResearchSubject
import dev.ohs.fhir.model.r5.Resource
import dev.ohs.fhir.model.r5.RiskAssessment
import dev.ohs.fhir.model.r5.Schedule
import dev.ohs.fhir.model.r5.SearchParameter
import dev.ohs.fhir.model.r5.ServiceRequest
import dev.ohs.fhir.model.r5.Slot
import dev.ohs.fhir.model.r5.Specimen
import dev.ohs.fhir.model.r5.SpecimenDefinition
import dev.ohs.fhir.model.r5.StructureDefinition
import dev.ohs.fhir.model.r5.StructureMap
import dev.ohs.fhir.model.r5.Subscription
import dev.ohs.fhir.model.r5.SubscriptionStatus
import dev.ohs.fhir.model.r5.SubscriptionTopic
import dev.ohs.fhir.model.r5.Substance
import dev.ohs.fhir.model.r5.SubstanceDefinition
import dev.ohs.fhir.model.r5.SubstanceNucleicAcid
import dev.ohs.fhir.model.r5.SubstancePolymer
import dev.ohs.fhir.model.r5.SubstanceProtein
import dev.ohs.fhir.model.r5.SubstanceReferenceInformation
import dev.ohs.fhir.model.r5.SubstanceSourceMaterial
import dev.ohs.fhir.model.r5.SupplyDelivery
import dev.ohs.fhir.model.r5.SupplyRequest
import dev.ohs.fhir.model.r5.Task
import dev.ohs.fhir.model.r5.TerminologyCapabilities
import dev.ohs.fhir.model.r5.TestPlan
import dev.ohs.fhir.model.r5.TestReport
import dev.ohs.fhir.model.r5.TestScript
import dev.ohs.fhir.model.r5.Transport
import dev.ohs.fhir.model.r5.ValueSet
import dev.ohs.fhir.model.r5.VerificationResult
import dev.ohs.fhir.model.r5.VisionPrescription
import dev.ohs.fhir.model.r5.terminologies.ResourceType
import kotlin.Any
import kotlin.Boolean
import kotlin.String
import kotlin.collections.List as CollectionsList

internal fun Resource.getFhirType(): FhirR5Type? =
  when (this) {
    is Account -> FhirR5ResourceType(ResourceType.Account)
    is ActivityDefinition -> FhirR5ResourceType(ResourceType.ActivityDefinition)
    is ActorDefinition -> FhirR5ResourceType(ResourceType.ActorDefinition)
    is AdministrableProductDefinition ->
      FhirR5ResourceType(ResourceType.AdministrableProductDefinition)
    is AdverseEvent -> FhirR5ResourceType(ResourceType.AdverseEvent)
    is AllergyIntolerance -> FhirR5ResourceType(ResourceType.AllergyIntolerance)
    is Appointment -> FhirR5ResourceType(ResourceType.Appointment)
    is AppointmentResponse -> FhirR5ResourceType(ResourceType.AppointmentResponse)
    is ArtifactAssessment -> FhirR5ResourceType(ResourceType.ArtifactAssessment)
    is AuditEvent -> FhirR5ResourceType(ResourceType.AuditEvent)
    is Basic -> FhirR5ResourceType(ResourceType.Basic)
    is Binary -> FhirR5ResourceType(ResourceType.Binary)
    is BiologicallyDerivedProduct -> FhirR5ResourceType(ResourceType.BiologicallyDerivedProduct)
    is BiologicallyDerivedProductDispense ->
      FhirR5ResourceType(ResourceType.BiologicallyDerivedProductDispense)
    is BodyStructure -> FhirR5ResourceType(ResourceType.BodyStructure)
    is Bundle -> FhirR5ResourceType(ResourceType.Bundle)
    is CapabilityStatement -> FhirR5ResourceType(ResourceType.CapabilityStatement)
    is CarePlan -> FhirR5ResourceType(ResourceType.CarePlan)
    is CareTeam -> FhirR5ResourceType(ResourceType.CareTeam)
    is ChargeItem -> FhirR5ResourceType(ResourceType.ChargeItem)
    is ChargeItemDefinition -> FhirR5ResourceType(ResourceType.ChargeItemDefinition)
    is Citation -> FhirR5ResourceType(ResourceType.Citation)
    is Claim -> FhirR5ResourceType(ResourceType.Claim)
    is ClaimResponse -> FhirR5ResourceType(ResourceType.ClaimResponse)
    is ClinicalImpression -> FhirR5ResourceType(ResourceType.ClinicalImpression)
    is ClinicalUseDefinition -> FhirR5ResourceType(ResourceType.ClinicalUseDefinition)
    is CodeSystem -> FhirR5ResourceType(ResourceType.CodeSystem)
    is Communication -> FhirR5ResourceType(ResourceType.Communication)
    is CommunicationRequest -> FhirR5ResourceType(ResourceType.CommunicationRequest)
    is CompartmentDefinition -> FhirR5ResourceType(ResourceType.CompartmentDefinition)
    is Composition -> FhirR5ResourceType(ResourceType.Composition)
    is ConceptMap -> FhirR5ResourceType(ResourceType.ConceptMap)
    is Condition -> FhirR5ResourceType(ResourceType.Condition)
    is ConditionDefinition -> FhirR5ResourceType(ResourceType.ConditionDefinition)
    is Consent -> FhirR5ResourceType(ResourceType.Consent)
    is Contract -> FhirR5ResourceType(ResourceType.Contract)
    is Coverage -> FhirR5ResourceType(ResourceType.Coverage)
    is CoverageEligibilityRequest -> FhirR5ResourceType(ResourceType.CoverageEligibilityRequest)
    is CoverageEligibilityResponse -> FhirR5ResourceType(ResourceType.CoverageEligibilityResponse)
    is DetectedIssue -> FhirR5ResourceType(ResourceType.DetectedIssue)
    is Device -> FhirR5ResourceType(ResourceType.Device)
    is DeviceAssociation -> FhirR5ResourceType(ResourceType.DeviceAssociation)
    is DeviceDefinition -> FhirR5ResourceType(ResourceType.DeviceDefinition)
    is DeviceDispense -> FhirR5ResourceType(ResourceType.DeviceDispense)
    is DeviceMetric -> FhirR5ResourceType(ResourceType.DeviceMetric)
    is DeviceRequest -> FhirR5ResourceType(ResourceType.DeviceRequest)
    is DeviceUsage -> FhirR5ResourceType(ResourceType.DeviceUsage)
    is DiagnosticReport -> FhirR5ResourceType(ResourceType.DiagnosticReport)
    is DocumentReference -> FhirR5ResourceType(ResourceType.DocumentReference)
    is Encounter -> FhirR5ResourceType(ResourceType.Encounter)
    is EncounterHistory -> FhirR5ResourceType(ResourceType.EncounterHistory)
    is Endpoint -> FhirR5ResourceType(ResourceType.Endpoint)
    is EnrollmentRequest -> FhirR5ResourceType(ResourceType.EnrollmentRequest)
    is EnrollmentResponse -> FhirR5ResourceType(ResourceType.EnrollmentResponse)
    is EpisodeOfCare -> FhirR5ResourceType(ResourceType.EpisodeOfCare)
    is EventDefinition -> FhirR5ResourceType(ResourceType.EventDefinition)
    is Evidence -> FhirR5ResourceType(ResourceType.Evidence)
    is EvidenceReport -> FhirR5ResourceType(ResourceType.EvidenceReport)
    is EvidenceVariable -> FhirR5ResourceType(ResourceType.EvidenceVariable)
    is ExampleScenario -> FhirR5ResourceType(ResourceType.ExampleScenario)
    is ExplanationOfBenefit -> FhirR5ResourceType(ResourceType.ExplanationOfBenefit)
    is FamilyMemberHistory -> FhirR5ResourceType(ResourceType.FamilyMemberHistory)
    is Flag -> FhirR5ResourceType(ResourceType.Flag)
    is FormularyItem -> FhirR5ResourceType(ResourceType.FormularyItem)
    is GenomicStudy -> FhirR5ResourceType(ResourceType.GenomicStudy)
    is Goal -> FhirR5ResourceType(ResourceType.Goal)
    is GraphDefinition -> FhirR5ResourceType(ResourceType.GraphDefinition)
    is Group -> FhirR5ResourceType(ResourceType.Group)
    is GuidanceResponse -> FhirR5ResourceType(ResourceType.GuidanceResponse)
    is HealthcareService -> FhirR5ResourceType(ResourceType.HealthcareService)
    is ImagingSelection -> FhirR5ResourceType(ResourceType.ImagingSelection)
    is ImagingStudy -> FhirR5ResourceType(ResourceType.ImagingStudy)
    is Immunization -> FhirR5ResourceType(ResourceType.Immunization)
    is ImmunizationEvaluation -> FhirR5ResourceType(ResourceType.ImmunizationEvaluation)
    is ImmunizationRecommendation -> FhirR5ResourceType(ResourceType.ImmunizationRecommendation)
    is ImplementationGuide -> FhirR5ResourceType(ResourceType.ImplementationGuide)
    is Ingredient -> FhirR5ResourceType(ResourceType.Ingredient)
    is InsurancePlan -> FhirR5ResourceType(ResourceType.InsurancePlan)
    is InventoryItem -> FhirR5ResourceType(ResourceType.InventoryItem)
    is InventoryReport -> FhirR5ResourceType(ResourceType.InventoryReport)
    is Invoice -> FhirR5ResourceType(ResourceType.Invoice)
    is Library -> FhirR5ResourceType(ResourceType.Library)
    is Linkage -> FhirR5ResourceType(ResourceType.Linkage)
    is R5List -> FhirR5ResourceType(ResourceType.List)
    is Location -> FhirR5ResourceType(ResourceType.Location)
    is ManufacturedItemDefinition -> FhirR5ResourceType(ResourceType.ManufacturedItemDefinition)
    is Measure -> FhirR5ResourceType(ResourceType.Measure)
    is MeasureReport -> FhirR5ResourceType(ResourceType.MeasureReport)
    is Medication -> FhirR5ResourceType(ResourceType.Medication)
    is MedicationAdministration -> FhirR5ResourceType(ResourceType.MedicationAdministration)
    is MedicationDispense -> FhirR5ResourceType(ResourceType.MedicationDispense)
    is MedicationKnowledge -> FhirR5ResourceType(ResourceType.MedicationKnowledge)
    is MedicationRequest -> FhirR5ResourceType(ResourceType.MedicationRequest)
    is MedicationStatement -> FhirR5ResourceType(ResourceType.MedicationStatement)
    is MedicinalProductDefinition -> FhirR5ResourceType(ResourceType.MedicinalProductDefinition)
    is MessageDefinition -> FhirR5ResourceType(ResourceType.MessageDefinition)
    is MessageHeader -> FhirR5ResourceType(ResourceType.MessageHeader)
    is MolecularSequence -> FhirR5ResourceType(ResourceType.MolecularSequence)
    is NamingSystem -> FhirR5ResourceType(ResourceType.NamingSystem)
    is NutritionIntake -> FhirR5ResourceType(ResourceType.NutritionIntake)
    is NutritionOrder -> FhirR5ResourceType(ResourceType.NutritionOrder)
    is NutritionProduct -> FhirR5ResourceType(ResourceType.NutritionProduct)
    is Observation -> FhirR5ResourceType(ResourceType.Observation)
    is ObservationDefinition -> FhirR5ResourceType(ResourceType.ObservationDefinition)
    is OperationDefinition -> FhirR5ResourceType(ResourceType.OperationDefinition)
    is OperationOutcome -> FhirR5ResourceType(ResourceType.OperationOutcome)
    is Organization -> FhirR5ResourceType(ResourceType.Organization)
    is OrganizationAffiliation -> FhirR5ResourceType(ResourceType.OrganizationAffiliation)
    is PackagedProductDefinition -> FhirR5ResourceType(ResourceType.PackagedProductDefinition)
    is Parameters -> FhirR5ResourceType(ResourceType.Parameters)
    is Patient -> FhirR5ResourceType(ResourceType.Patient)
    is PaymentNotice -> FhirR5ResourceType(ResourceType.PaymentNotice)
    is PaymentReconciliation -> FhirR5ResourceType(ResourceType.PaymentReconciliation)
    is Permission -> FhirR5ResourceType(ResourceType.Permission)
    is Person -> FhirR5ResourceType(ResourceType.Person)
    is PlanDefinition -> FhirR5ResourceType(ResourceType.PlanDefinition)
    is Practitioner -> FhirR5ResourceType(ResourceType.Practitioner)
    is PractitionerRole -> FhirR5ResourceType(ResourceType.PractitionerRole)
    is Procedure -> FhirR5ResourceType(ResourceType.Procedure)
    is Provenance -> FhirR5ResourceType(ResourceType.Provenance)
    is Questionnaire -> FhirR5ResourceType(ResourceType.Questionnaire)
    is QuestionnaireResponse -> FhirR5ResourceType(ResourceType.QuestionnaireResponse)
    is RegulatedAuthorization -> FhirR5ResourceType(ResourceType.RegulatedAuthorization)
    is RelatedPerson -> FhirR5ResourceType(ResourceType.RelatedPerson)
    is RequestOrchestration -> FhirR5ResourceType(ResourceType.RequestOrchestration)
    is Requirements -> FhirR5ResourceType(ResourceType.Requirements)
    is ResearchStudy -> FhirR5ResourceType(ResourceType.ResearchStudy)
    is ResearchSubject -> FhirR5ResourceType(ResourceType.ResearchSubject)
    is RiskAssessment -> FhirR5ResourceType(ResourceType.RiskAssessment)
    is Schedule -> FhirR5ResourceType(ResourceType.Schedule)
    is SearchParameter -> FhirR5ResourceType(ResourceType.SearchParameter)
    is ServiceRequest -> FhirR5ResourceType(ResourceType.ServiceRequest)
    is Slot -> FhirR5ResourceType(ResourceType.Slot)
    is Specimen -> FhirR5ResourceType(ResourceType.Specimen)
    is SpecimenDefinition -> FhirR5ResourceType(ResourceType.SpecimenDefinition)
    is StructureDefinition -> FhirR5ResourceType(ResourceType.StructureDefinition)
    is StructureMap -> FhirR5ResourceType(ResourceType.StructureMap)
    is Subscription -> FhirR5ResourceType(ResourceType.Subscription)
    is SubscriptionStatus -> FhirR5ResourceType(ResourceType.SubscriptionStatus)
    is SubscriptionTopic -> FhirR5ResourceType(ResourceType.SubscriptionTopic)
    is Substance -> FhirR5ResourceType(ResourceType.Substance)
    is SubstanceDefinition -> FhirR5ResourceType(ResourceType.SubstanceDefinition)
    is SubstanceNucleicAcid -> FhirR5ResourceType(ResourceType.SubstanceNucleicAcid)
    is SubstancePolymer -> FhirR5ResourceType(ResourceType.SubstancePolymer)
    is SubstanceProtein -> FhirR5ResourceType(ResourceType.SubstanceProtein)
    is SubstanceReferenceInformation ->
      FhirR5ResourceType(ResourceType.SubstanceReferenceInformation)
    is SubstanceSourceMaterial -> FhirR5ResourceType(ResourceType.SubstanceSourceMaterial)
    is SupplyDelivery -> FhirR5ResourceType(ResourceType.SupplyDelivery)
    is SupplyRequest -> FhirR5ResourceType(ResourceType.SupplyRequest)
    is Task -> FhirR5ResourceType(ResourceType.Task)
    is TerminologyCapabilities -> FhirR5ResourceType(ResourceType.TerminologyCapabilities)
    is TestPlan -> FhirR5ResourceType(ResourceType.TestPlan)
    is TestReport -> FhirR5ResourceType(ResourceType.TestReport)
    is TestScript -> FhirR5ResourceType(ResourceType.TestScript)
    is Transport -> FhirR5ResourceType(ResourceType.Transport)
    is ValueSet -> FhirR5ResourceType(ResourceType.ValueSet)
    is VerificationResult -> FhirR5ResourceType(ResourceType.VerificationResult)
    is VisionPrescription -> FhirR5ResourceType(ResourceType.VisionPrescription)
    else -> null
  }

