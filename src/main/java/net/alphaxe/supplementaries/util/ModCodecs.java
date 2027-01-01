package net.alphaxe.supplementaries.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;

public final class ModCodecs {

    public static final Codec<Integer> HEX_CODEC =
            Codec.STRING.comapFlatMap(value -> {
                try {
                    return DataResult.success(
                            Integer.parseInt(value, 16)
                    );
                } catch (NumberFormatException exception) {
                    return DataResult.error(
                            () -> "Invalid hexadecimal color: " + value
                    );
                }
            }, Integer::toHexString);

    private ModCodecs() {}
}