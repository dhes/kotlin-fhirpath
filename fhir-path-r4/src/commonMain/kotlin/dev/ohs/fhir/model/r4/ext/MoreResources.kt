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

package dev.ohs.fhir.model.r4.ext

import dev.ohs.fhir.fhirpath.types.FhirR4ResourceType
import dev.ohs.fhir.fhirpath.types.FhirR4Type
import dev.ohs.fhir.model.r4.Account
import dev.ohs.fhir.model.r4.ActivityDefinition
import dev.ohs.fhir.model.r4.AdverseEvent
import dev.ohs.fhir.model.r4.AllergyIntolerance
import dev.ohs.fhir.model.r4.Appointment
import dev.ohs.fhir.model.r4.AppointmentResponse
import dev.ohs.fhir.model.r4.AuditEvent
import dev.ohs.fhir.model.r4.Basic
import dev.ohs.fhir.model.r4.Binary
import dev.ohs.fhir.model.r4.BiologicallyDerivedProduct
import dev.ohs.fhir.model.r4.BodyStructure
import dev.ohs.fhir.model.r4.Bundle
import dev.ohs.fhir.model.r4.CapabilityStatement
import dev.ohs.fhir.model.r4.CarePlan
import dev.ohs.fhir.model.r4.CareTeam
import dev.ohs.fhir.model.r4.CatalogEntry
import dev.ohs.fhir.model.r4.ChargeItem
import dev.ohs.fhir.model.r4.ChargeItemDefinition
import dev.ohs.fhir.model.r4.Claim
import dev.ohs.fhir.model.r4.ClaimResponse
import dev.ohs.fhir.model.r4.ClinicalImpression
import dev.ohs.fhir.model.r4.CodeSystem
import dev.ohs.fhir.model.r4.Communication
import dev.ohs.fhir.model.r4.CommunicationRequest
import dev.ohs.fhir.model.r4.CompartmentDefinition
import dev.ohs.fhir.model.r4.Composition
import dev.ohs.fhir.model.r4.ConceptMap
import dev.ohs.fhir.model.r4.Condition
import dev.ohs.fhir.model.r4.Consent
import dev.ohs.fhir.model.r4.Contract
import dev.ohs.fhir.model.r4.Coverage
import dev.ohs.fhir.model.r4.CoverageEligibilityRequest
import dev.ohs.fhir.model.r4.CoverageEligibilityResponse
import dev.ohs.fhir.model.r4.DetectedIssue
import dev.ohs.fhir.model.r4.Device
import dev.ohs.fhir.model.r4.DeviceDefinition
import dev.ohs.fhir.model.r4.DeviceMetric
import dev.ohs.fhir.model.r4.DeviceRequest
import dev.ohs.fhir.model.r4.DeviceUseStatement
import dev.ohs.fhir.model.r4.DiagnosticReport
import dev.ohs.fhir.model.r4.DocumentManifest
import dev.ohs.fhir.model.r4.DocumentReference
import dev.ohs.fhir.model.r4.EffectEvidenceSynthesis
import dev.ohs.fhir.model.r4.Encounter
import dev.ohs.fhir.model.r4.Endpoint
import dev.ohs.fhir.model.r4.EnrollmentRequest
import dev.ohs.fhir.model.r4.EnrollmentResponse
import dev.ohs.fhir.model.r4.EpisodeOfCare
import dev.ohs.fhir.model.r4.EventDefinition
import dev.ohs.fhir.model.r4.Evidence
import dev.ohs.fhir.model.r4.EvidenceVariable
import dev.ohs.fhir.model.r4.ExampleScenario
import dev.ohs.fhir.model.r4.ExplanationOfBenefit
import dev.ohs.fhir.model.r4.FamilyMemberHistory
import dev.ohs.fhir.model.r4.Flag
import dev.ohs.fhir.model.r4.Goal
import dev.ohs.fhir.model.r4.GraphDefinition
import dev.ohs.fhir.model.r4.Group
import dev.ohs.fhir.model.r4.GuidanceResponse
import dev.ohs.fhir.model.r4.HealthcareService
import dev.ohs.fhir.model.r4.ImagingStudy
import dev.ohs.fhir.model.r4.Immunization
import dev.ohs.fhir.model.r4.ImmunizationEvaluation
import dev.ohs.fhir.model.r4.ImmunizationRecommendation
import dev.ohs.fhir.model.r4.ImplementationGuide
import dev.ohs.fhir.model.r4.InsurancePlan
import dev.ohs.fhir.model.r4.Invoice
import dev.ohs.fhir.model.r4.Library
import dev.ohs.fhir.model.r4.Linkage
import dev.ohs.fhir.model.r4.List as R4List
import dev.ohs.fhir.model.r4.Location
import dev.ohs.fhir.model.r4.Measure
import dev.ohs.fhir.model.r4.MeasureReport
import dev.ohs.fhir.model.r4.Media
import dev.ohs.fhir.model.r4.Medication
import dev.ohs.fhir.model.r4.MedicationAdministration
import dev.ohs.fhir.model.r4.MedicationDispense
import dev.ohs.fhir.model.r4.MedicationKnowledge
import dev.ohs.fhir.model.r4.MedicationRequest
import dev.ohs.fhir.model.r4.MedicationStatement
import dev.ohs.fhir.model.r4.MedicinalProduct
import dev.ohs.fhir.model.r4.MedicinalProductAuthorization
import dev.ohs.fhir.model.r4.MedicinalProductContraindication
import dev.ohs.fhir.model.r4.MedicinalProductIndication
import dev.ohs.fhir.model.r4.MedicinalProductIngredient
import dev.ohs.fhir.model.r4.MedicinalProductInteraction
import dev.ohs.fhir.model.r4.MedicinalProductManufactured
import dev.ohs.fhir.model.r4.MedicinalProductPackaged
import dev.ohs.fhir.model.r4.MedicinalProductPharmaceutical
import dev.ohs.fhir.model.r4.MedicinalProductUndesirableEffect
import dev.ohs.fhir.model.r4.MessageDefinition
import dev.ohs.fhir.model.r4.MessageHeader
import dev.ohs.fhir.model.r4.MolecularSequence
import dev.ohs.fhir.model.r4.NamingSystem
import dev.ohs.fhir.model.r4.NutritionOrder
import dev.ohs.fhir.model.r4.Observation
import dev.ohs.fhir.model.r4.ObservationDefinition
import dev.ohs.fhir.model.r4.OperationDefinition
import dev.ohs.fhir.model.r4.OperationOutcome
import dev.ohs.fhir.model.r4.Organization
import dev.ohs.fhir.model.r4.OrganizationAffiliation
import dev.ohs.fhir.model.r4.Parameters
import dev.ohs.fhir.model.r4.Patient
import dev.ohs.fhir.model.r4.PaymentNotice
import dev.ohs.fhir.model.r4.PaymentReconciliation
import dev.ohs.fhir.model.r4.Person
import dev.ohs.fhir.model.r4.PlanDefinition
import dev.ohs.fhir.model.r4.Practitioner
import dev.ohs.fhir.model.r4.PractitionerRole
import dev.ohs.fhir.model.r4.Procedure
import dev.ohs.fhir.model.r4.Provenance
import dev.ohs.fhir.model.r4.Questionnaire
import dev.ohs.fhir.model.r4.QuestionnaireResponse
import dev.ohs.fhir.model.r4.RelatedPerson
import dev.ohs.fhir.model.r4.RequestGroup
import dev.ohs.fhir.model.r4.ResearchDefinition
import dev.ohs.fhir.model.r4.ResearchElementDefinition
import dev.ohs.fhir.model.r4.ResearchStudy
import dev.ohs.fhir.model.r4.ResearchSubject
import dev.ohs.fhir.model.r4.Resource
import dev.ohs.fhir.model.r4.RiskAssessment
import dev.ohs.fhir.model.r4.RiskEvidenceSynthesis
import dev.ohs.fhir.model.r4.Schedule
import dev.ohs.fhir.model.r4.SearchParameter
import dev.ohs.fhir.model.r4.ServiceRequest
import dev.ohs.fhir.model.r4.Slot
import dev.ohs.fhir.model.r4.Specimen
import dev.ohs.fhir.model.r4.SpecimenDefinition
import dev.ohs.fhir.model.r4.StructureDefinition
import dev.ohs.fhir.model.r4.StructureMap
import dev.ohs.fhir.model.r4.Subscription
import dev.ohs.fhir.model.r4.Substance
import dev.ohs.fhir.model.r4.SubstanceNucleicAcid
import dev.ohs.fhir.model.r4.SubstancePolymer
import dev.ohs.fhir.model.r4.SubstanceProtein
import dev.ohs.fhir.model.r4.SubstanceReferenceInformation
import dev.ohs.fhir.model.r4.SubstanceSourceMaterial
import dev.ohs.fhir.model.r4.SubstanceSpecification
import dev.ohs.fhir.model.r4.SupplyDelivery
import dev.ohs.fhir.model.r4.SupplyRequest
import dev.ohs.fhir.model.r4.Task
import dev.ohs.fhir.model.r4.TerminologyCapabilities
import dev.ohs.fhir.model.r4.TestReport
import dev.ohs.fhir.model.r4.TestScript
import dev.ohs.fhir.model.r4.ValueSet
import dev.ohs.fhir.model.r4.VerificationResult
import dev.ohs.fhir.model.r4.VisionPrescription
import dev.ohs.fhir.model.r4.terminologies.ResourceType
import kotlin.Any
import kotlin.Boolean
import kotlin.String
import kotlin.collections.List as CollectionsList

internal fun Resource.getFhirType(): FhirR4Type? =
  when (this) {
    is Account -> FhirR4ResourceType(ResourceType.Account)
    is ActivityDefinition -> FhirR4ResourceType(ResourceType.ActivityDefinition)
    is AdverseEvent -> FhirR4ResourceType(ResourceType.AdverseEvent)
    is AllergyIntolerance -> FhirR4ResourceType(ResourceType.AllergyIntolerance)
    is Appointment -> FhirR4ResourceType(ResourceType.Appointment)
    is AppointmentResponse -> FhirR4ResourceType(ResourceType.AppointmentResponse)
    is AuditEvent -> FhirR4ResourceType(ResourceType.AuditEvent)
    is Basic -> FhirR4ResourceType(ResourceType.Basic)
    is Binary -> FhirR4ResourceType(ResourceType.Binary)
    is BiologicallyDerivedProduct -> FhirR4ResourceType(ResourceType.BiologicallyDerivedProduct)
    is BodyStructure -> FhirR4ResourceType(ResourceType.BodyStructure)
    is Bundle -> FhirR4ResourceType(ResourceType.Bundle)
    is CapabilityStatement -> FhirR4ResourceType(ResourceType.CapabilityStatement)
    is CarePlan -> FhirR4ResourceType(ResourceType.CarePlan)
    is CareTeam -> FhirR4ResourceType(ResourceType.CareTeam)
    is CatalogEntry -> FhirR4ResourceType(ResourceType.CatalogEntry)
    is ChargeItem -> FhirR4ResourceType(ResourceType.ChargeItem)
    is ChargeItemDefinition -> FhirR4ResourceType(ResourceType.ChargeItemDefinition)
    is Claim -> FhirR4ResourceType(ResourceType.Claim)
    is ClaimResponse -> FhirR4ResourceType(ResourceType.ClaimResponse)
    is ClinicalImpression -> FhirR4ResourceType(ResourceType.ClinicalImpression)
    is CodeSystem -> FhirR4ResourceType(ResourceType.CodeSystem)
    is Communication -> FhirR4ResourceType(ResourceType.Communication)
    is CommunicationRequest -> FhirR4ResourceType(ResourceType.CommunicationRequest)
    is CompartmentDefinition -> FhirR4ResourceType(ResourceType.CompartmentDefinition)
    is Composition -> FhirR4ResourceType(ResourceType.Composition)
    is ConceptMap -> FhirR4ResourceType(ResourceType.ConceptMap)
    is Condition -> FhirR4ResourceType(ResourceType.Condition)
    is Consent -> FhirR4ResourceType(ResourceType.Consent)
    is Contract -> FhirR4ResourceType(ResourceType.Contract)
    is Coverage -> FhirR4ResourceType(ResourceType.Coverage)
    is CoverageEligibilityRequest -> FhirR4ResourceType(ResourceType.CoverageEligibilityRequest)
    is CoverageEligibilityResponse -> FhirR4ResourceType(ResourceType.CoverageEligibilityResponse)
    is DetectedIssue -> FhirR4ResourceType(ResourceType.DetectedIssue)
    is Device -> FhirR4ResourceType(ResourceType.Device)
    is DeviceDefinition -> FhirR4ResourceType(ResourceType.DeviceDefinition)
    is DeviceMetric -> FhirR4ResourceType(ResourceType.DeviceMetric)
    is DeviceRequest -> FhirR4ResourceType(ResourceType.DeviceRequest)
    is DeviceUseStatement -> FhirR4ResourceType(ResourceType.DeviceUseStatement)
    is DiagnosticReport -> FhirR4ResourceType(ResourceType.DiagnosticReport)
    is DocumentManifest -> FhirR4ResourceType(ResourceType.DocumentManifest)
    is DocumentReference -> FhirR4ResourceType(ResourceType.DocumentReference)
    is EffectEvidenceSynthesis -> FhirR4ResourceType(ResourceType.EffectEvidenceSynthesis)
    is Encounter -> FhirR4ResourceType(ResourceType.Encounter)
    is Endpoint -> FhirR4ResourceType(ResourceType.Endpoint)
    is EnrollmentRequest -> FhirR4ResourceType(ResourceType.EnrollmentRequest)
    is EnrollmentResponse -> FhirR4ResourceType(ResourceType.EnrollmentResponse)
    is EpisodeOfCare -> FhirR4ResourceType(ResourceType.EpisodeOfCare)
    is EventDefinition -> FhirR4ResourceType(ResourceType.EventDefinition)
    is Evidence -> FhirR4ResourceType(ResourceType.Evidence)
    is EvidenceVariable -> FhirR4ResourceType(ResourceType.EvidenceVariable)
    is ExampleScenario -> FhirR4ResourceType(ResourceType.ExampleScenario)
    is ExplanationOfBenefit -> FhirR4ResourceType(ResourceType.ExplanationOfBenefit)
    is FamilyMemberHistory -> FhirR4ResourceType(ResourceType.FamilyMemberHistory)
    is Flag -> FhirR4ResourceType(ResourceType.Flag)
    is Goal -> FhirR4ResourceType(ResourceType.Goal)
    is GraphDefinition -> FhirR4ResourceType(ResourceType.GraphDefinition)
    is Group -> FhirR4ResourceType(ResourceType.Group)
    is GuidanceResponse -> FhirR4ResourceType(ResourceType.GuidanceResponse)
    is HealthcareService -> FhirR4ResourceType(ResourceType.HealthcareService)
    is ImagingStudy -> FhirR4ResourceType(ResourceType.ImagingStudy)
    is Immunization -> FhirR4ResourceType(ResourceType.Immunization)
    is ImmunizationEvaluation -> FhirR4ResourceType(ResourceType.ImmunizationEvaluation)
    is ImmunizationRecommendation -> FhirR4ResourceType(ResourceType.ImmunizationRecommendation)
    is ImplementationGuide -> FhirR4ResourceType(ResourceType.ImplementationGuide)
    is InsurancePlan -> FhirR4ResourceType(ResourceType.InsurancePlan)
    is Invoice -> FhirR4ResourceType(ResourceType.Invoice)
    is Library -> FhirR4ResourceType(ResourceType.Library)
    is Linkage -> FhirR4ResourceType(ResourceType.Linkage)
    is R4List -> FhirR4ResourceType(ResourceType.List)
    is Location -> FhirR4ResourceType(ResourceType.Location)
    is Measure -> FhirR4ResourceType(ResourceType.Measure)
    is MeasureReport -> FhirR4ResourceType(ResourceType.MeasureReport)
    is Media -> FhirR4ResourceType(ResourceType.Media)
    is Medication -> FhirR4ResourceType(ResourceType.Medication)
    is MedicationAdministration -> FhirR4ResourceType(ResourceType.MedicationAdministration)
    is MedicationDispense -> FhirR4ResourceType(ResourceType.MedicationDispense)
    is MedicationKnowledge -> FhirR4ResourceType(ResourceType.MedicationKnowledge)
    is MedicationRequest -> FhirR4ResourceType(ResourceType.MedicationRequest)
    is MedicationStatement -> FhirR4ResourceType(ResourceType.MedicationStatement)
    is MedicinalProduct -> FhirR4ResourceType(ResourceType.MedicinalProduct)
    is MedicinalProductAuthorization ->
      FhirR4ResourceType(ResourceType.MedicinalProductAuthorization)
    is MedicinalProductContraindication ->
      FhirR4ResourceType(ResourceType.MedicinalProductContraindication)
    is MedicinalProductIndication -> FhirR4ResourceType(ResourceType.MedicinalProductIndication)
    is MedicinalProductIngredient -> FhirR4ResourceType(ResourceType.MedicinalProductIngredient)
    is MedicinalProductInteraction -> FhirR4ResourceType(ResourceType.MedicinalProductInteraction)
    is MedicinalProductManufactured -> FhirR4ResourceType(ResourceType.MedicinalProductManufactured)
    is MedicinalProductPackaged -> FhirR4ResourceType(ResourceType.MedicinalProductPackaged)
    is MedicinalProductPharmaceutical ->
      FhirR4ResourceType(ResourceType.MedicinalProductPharmaceutical)
    is MedicinalProductUndesirableEffect ->
      FhirR4ResourceType(ResourceType.MedicinalProductUndesirableEffect)
    is MessageDefinition -> FhirR4ResourceType(ResourceType.MessageDefinition)
    is MessageHeader -> FhirR4ResourceType(ResourceType.MessageHeader)
    is MolecularSequence -> FhirR4ResourceType(ResourceType.MolecularSequence)
    is NamingSystem -> FhirR4ResourceType(ResourceType.NamingSystem)
    is NutritionOrder -> FhirR4ResourceType(ResourceType.NutritionOrder)
    is Observation -> FhirR4ResourceType(ResourceType.Observation)
    is ObservationDefinition -> FhirR4ResourceType(ResourceType.ObservationDefinition)
    is OperationDefinition -> FhirR4ResourceType(ResourceType.OperationDefinition)
    is OperationOutcome -> FhirR4ResourceType(ResourceType.OperationOutcome)
    is Organization -> FhirR4ResourceType(ResourceType.Organization)
    is OrganizationAffiliation -> FhirR4ResourceType(ResourceType.OrganizationAffiliation)
    is Parameters -> FhirR4ResourceType(ResourceType.Parameters)
    is Patient -> FhirR4ResourceType(ResourceType.Patient)
    is PaymentNotice -> FhirR4ResourceType(ResourceType.PaymentNotice)
    is PaymentReconciliation -> FhirR4ResourceType(ResourceType.PaymentReconciliation)
    is Person -> FhirR4ResourceType(ResourceType.Person)
    is PlanDefinition -> FhirR4ResourceType(ResourceType.PlanDefinition)
    is Practitioner -> FhirR4ResourceType(ResourceType.Practitioner)
    is PractitionerRole -> FhirR4ResourceType(ResourceType.PractitionerRole)
    is Procedure -> FhirR4ResourceType(ResourceType.Procedure)
    is Provenance -> FhirR4ResourceType(ResourceType.Provenance)
    is Questionnaire -> FhirR4ResourceType(ResourceType.Questionnaire)
    is QuestionnaireResponse -> FhirR4ResourceType(ResourceType.QuestionnaireResponse)
    is RelatedPerson -> FhirR4ResourceType(ResourceType.RelatedPerson)
    is RequestGroup -> FhirR4ResourceType(ResourceType.RequestGroup)
    is ResearchDefinition -> FhirR4ResourceType(ResourceType.ResearchDefinition)
    is ResearchElementDefinition -> FhirR4ResourceType(ResourceType.ResearchElementDefinition)
    is ResearchStudy -> FhirR4ResourceType(ResourceType.ResearchStudy)
    is ResearchSubject -> FhirR4ResourceType(ResourceType.ResearchSubject)
    is RiskAssessment -> FhirR4ResourceType(ResourceType.RiskAssessment)
    is RiskEvidenceSynthesis -> FhirR4ResourceType(ResourceType.RiskEvidenceSynthesis)
    is Schedule -> FhirR4ResourceType(ResourceType.Schedule)
    is SearchParameter -> FhirR4ResourceType(ResourceType.SearchParameter)
    is ServiceRequest -> FhirR4ResourceType(ResourceType.ServiceRequest)
    is Slot -> FhirR4ResourceType(ResourceType.Slot)
    is Specimen -> FhirR4ResourceType(ResourceType.Specimen)
    is SpecimenDefinition -> FhirR4ResourceType(ResourceType.SpecimenDefinition)
    is StructureDefinition -> FhirR4ResourceType(ResourceType.StructureDefinition)
    is StructureMap -> FhirR4ResourceType(ResourceType.StructureMap)
    is Subscription -> FhirR4ResourceType(ResourceType.Subscription)
    is Substance -> FhirR4ResourceType(ResourceType.Substance)
    is SubstanceNucleicAcid -> FhirR4ResourceType(ResourceType.SubstanceNucleicAcid)
    is SubstancePolymer -> FhirR4ResourceType(ResourceType.SubstancePolymer)
    is SubstanceProtein -> FhirR4ResourceType(ResourceType.SubstanceProtein)
    is SubstanceReferenceInformation ->
      FhirR4ResourceType(ResourceType.SubstanceReferenceInformation)
    is SubstanceSourceMaterial -> FhirR4ResourceType(ResourceType.SubstanceSourceMaterial)
    is SubstanceSpecification -> FhirR4ResourceType(ResourceType.SubstanceSpecification)
    is SupplyDelivery -> FhirR4ResourceType(ResourceType.SupplyDelivery)
    is SupplyRequest -> FhirR4ResourceType(ResourceType.SupplyRequest)
    is Task -> FhirR4ResourceType(ResourceType.Task)
    is TerminologyCapabilities -> FhirR4ResourceType(ResourceType.TerminologyCapabilities)
    is TestReport -> FhirR4ResourceType(ResourceType.TestReport)
    is TestScript -> FhirR4ResourceType(ResourceType.TestScript)
    is ValueSet -> FhirR4ResourceType(ResourceType.ValueSet)
    is VerificationResult -> FhirR4ResourceType(ResourceType.VerificationResult)
    is VisionPrescription -> FhirR4ResourceType(ResourceType.VisionPrescription)
    else -> null
  }

