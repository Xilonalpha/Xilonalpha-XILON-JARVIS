package com.xilon.jarvis
import org.junit.Assert.*
import org.junit.Test
class IdentityRoutingRegressionTest {
 @Test fun naturalIdentity() {
  listOf("vreau să-mi explici cine ești","spune-mi cine ești","prezintă-te","povestește-mi despre tine").forEach { assertNotNull(it,InstantReplies.reply(it)) }
 }
 @Test fun noCompoundOrNegatedDispatch() {
  listOf("spune-mi cine ești și deschide camera","nu spune-mi cine ești","scrie o poveste despre tine").forEach { assertNull(it,InstantReplies.reply(it)) }
 }
}
