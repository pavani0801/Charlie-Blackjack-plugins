package charlie.basicstrategy;
import charlie.basicstrategy.invalid.*;
import charlie.basicstrategy.section1.*;
import charlie.basicstrategy.section2.*;
import charlie.basicstrategy.section3.*;
import charlie.basicstrategy.section4.*;
import org.apache.logging.log4j.core.pattern.AbstractStyleNameConverter;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        Test00_12_2.class,
        Test01_12_2.class,
        Test00_12_7.class,
        Test01_12_7.class,
        Test00_5_2.class,
        Test01_5_2.class,
        Test00_5_7.class,
        Test01_5_7.class,
        Test00_A2_2.class,
        Test01_A2_2.class,
        Test00_A2_7.class,
        Test01_A2_7.class,
        Test00_22_2.class,
        Test01_22_2.class,
        Test00_22_7.class,
        Test01_22_7.class,
        NullHandTest.class,
        NullUpCardTest.class,
        OutOfBoundsHandTest.class,
        OutOfBoundsUpCardTest.class,
        TooLowHandTest.class,

})
public class TestSuite00 {}
