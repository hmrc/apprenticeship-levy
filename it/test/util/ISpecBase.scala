/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package util

import org.scalatest.OptionValues
import org.scalatest.concurrent.{IntegrationPatience, ScalaFutures}
import org.scalatest.matchers.must.Matchers
import org.scalatest.wordspec.AnyWordSpec
import org.scalatestplus.mockito.MockitoSugar
import org.scalatestplus.play.guice.GuiceOneAppPerSuite
import org.scalatestplus.scalacheck.ScalaCheckPropertyChecks
import play.api.Application
import play.api.inject.guice.GuiceApplicationBuilder

trait ISpecBase
  extends AnyWordSpec
  with Matchers
  with MockitoSugar
  with OptionValues
  with ScalaFutures
  with IntegrationPatience
  with GuiceOneAppPerSuite
  with WireMockHelper
  with ScalaCheckPropertyChecks
  with StubbingData {
  lazy val additionalApplicationConfig: Map[String, Any] = Map()

  def wireMockConfig(port: Int): Map[String, Any] = wireMockConfiguration(port) 
  
  override def fakeApplication(): Application = {
    val conf = wireMockConfiguration(server.port())

    GuiceApplicationBuilder()
      .configure(conf ++ additionalApplicationConfig)
      .build()
  }
}