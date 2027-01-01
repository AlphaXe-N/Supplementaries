package net.alphaxe.supplementaries;

import net.alphaxe.supplementaries.block.ModBlocks;
import net.alphaxe.supplementaries.block.entity.ModBlockEntities;
import net.alphaxe.supplementaries.entity.ModEntities;
import net.alphaxe.supplementaries.entity.dragon.CrossBreedingManager;
import net.alphaxe.supplementaries.entity.dragon.ModDragonAbilityTypes;
import net.alphaxe.supplementaries.entity.dragon.ModDragonBreeds;
import net.alphaxe.supplementaries.item.ModItemGroups;
import net.alphaxe.supplementaries.item.ModItems;
import net.alphaxe.supplementaries.network.ModNetworking;
import net.alphaxe.supplementaries.particle.ModParticles;
import net.alphaxe.supplementaries.sound.ModSounds;
import net.alphaxe.supplementaries.world.ModFeatures;
import net.alphaxe.supplementaries.world.gen.ModPlantGeneration;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Supplementaries implements ModInitializer {

	public static final String MOD_ID = "supplementaries";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);



	public static final String ADVANCEMENT_ADVENTURE_VOID_TOTEM_PATH =
			"adventure/totem_of_void_undying";

	public static final String ADVANCEMENT_VOID_TOTEM_TITLE =
			"advancements." + MOD_ID + "." +
					ADVANCEMENT_ADVENTURE_VOID_TOTEM_PATH.replace("/", ".") + ".title";

	public static final String ADVANCEMENT_VOID_TOTEM_DESC =
			"advancements." + MOD_ID + "." +
					ADVANCEMENT_ADVENTURE_VOID_TOTEM_PATH.replace("/", ".") + ".description";


	// Void Totem
	public static final String IS_FALL_DAMAGE_IMMUNE =
			"VoidTotemIsFallDamageImmune";

	public static final String LAST_SAVE_BLOCK_POS =
			"VoidTotemLastSaveBlockPos";

	public static final String ITEM_VOID_TOTEM =
			"totem_of_void_undying";

	public static final String TOOLTIP_VOID_TOTEM =
			"tooltip." + MOD_ID + "." + ITEM_VOID_TOTEM;

	// Advancements
	public static final String ADVANCEMENT_ADVENTURE_TOTEM_PATH =
			"adventure/totem_of_undying";


	// Networking
	public static final Identifier TOTEM_EFFECT_PACKET_LOCATION =
			Identifier.of(MOD_ID, "totem_effect_packet");

	// Optional integrations
	public static final String CURIOS_MOD_ID = "curios";
	public static final String TRINKETS_MOD_ID = "trinkets";

	@Override
	public void onInitialize() {
		ModDragonAbilityTypes.register();

		ModEntities.registerModEntities();
		ModBlocks.registerModBlocks();
		ModItems.registerModItems();
		ModItemGroups.registerItemGroups();

		ModSounds.registerSounds();
		ModFeatures.register();
		ModPlantGeneration.generatePlants();

		ModNetworking.registerPayloads();
		ModParticles.registerParticles();

		ModBlockEntities.registerBlockEntities();

		ModDragonBreeds.register();
		CrossBreedingManager.register();

		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CAVE_ROOT, 0.5F);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.CAVE_ROOT, 5, 100);
	}
}