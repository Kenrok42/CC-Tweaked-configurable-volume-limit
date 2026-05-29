package net.ei3.volumeconfigcc;

import java.util.List;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
public class Config {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.DoubleValue maxSpeakerVolume;

    static {
        BUILDER.push("speaker_settings");

        maxSpeakerVolume = BUILDER
                .comment("Max volume 10.0 by default")
                .defineInRange("maxVolume", 10.0, 0.0, 1000.0);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
