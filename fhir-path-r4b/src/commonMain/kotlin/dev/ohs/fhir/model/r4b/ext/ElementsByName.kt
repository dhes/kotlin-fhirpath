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

import dev.ohs.fhir.model.r4b.Enumeration
import dev.ohs.fhir.model.r4b.typeElementsOf

private val enumerationElements = listOf("id", "extension", "value")

internal fun Any.getProperty(name: String): Any? =
  if (this is Enumeration<*>) {
    when (name) {
      "id" -> id
      "extension" -> extension
      "value" -> value
      else -> null
    }
  } else {
    typeElementsOf(this)?.get(this, name)
  }

internal fun Any.hasProperty(name: String): Boolean = elementNames()?.contains(name) ?: false

internal fun Any.getAllChildren(): List<Any> {
  val names = elementNames() ?: return emptyList()
  return buildList {
    for (name in names) {
      when (val value = this@getAllChildren.getProperty(name)) {
        null -> {}
        is List<*> -> addAll(value.filterNotNull())
        else -> add(value)
      }
    }
  }
}

private fun Any.elementNames(): List<String>? =
  if (this is Enumeration<*>) enumerationElements else typeElementsOf(this)?.names
