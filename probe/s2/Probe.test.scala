import zio.test.*

object ProbeSpec extends ZIOSpecDefault:
  def spec = test("ok")(assertTrue(1 == 1))
