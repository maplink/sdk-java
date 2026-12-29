package global.maplink.toll.schema;

import global.maplink.json.JsonMapper;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;

class TollVehicleTypeTest {

    private final JsonMapper mapper = JsonMapper.loadDefault();

    @ParameterizedTest
    @EnumSource(value = TollVehicleType.class, names = {"TRUCK_WITH_TWO_SINGLE_AXIS", "TRUCK_WITH_TWO_SINGLE_AXLES"})
    void shouldReadAndWriteBothTwoSingleAxlesNames(TollVehicleType type) {
        String json = "\"" + type.name() + "\"";

        assertThat(mapper.fromJson(json.getBytes(StandardCharsets.UTF_8), TollVehicleType.class)).isEqualTo(type);
        assertThat(new String(mapper.toJson(type), StandardCharsets.UTF_8)).isEqualTo(json);
        assertThat(TollVehicleType.arrayOfNames()).contains(type.name());
    }
}
