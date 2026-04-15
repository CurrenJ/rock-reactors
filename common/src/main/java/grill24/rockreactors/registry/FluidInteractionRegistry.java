package grill24.rockreactors.registry;

import grill24.rockreactors.RockReactors;
import grill24.rockreactors.data.FluidInteractionData;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;

/**
 * Registry constants for fluid interactions.
 */
public class FluidInteractionRegistry {
    public static final ResourceKey<Registry<FluidInteractionData>> FLUID_INTERACTION_REGISTRY_KEY =
        ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath(RockReactors.MOD_ID, "fluid_interaction"));

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(RockReactors.MOD_ID, path);
    }
}
