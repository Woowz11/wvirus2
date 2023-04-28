
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.wvirus.two.init;

import woowz.wvirus.two.item.SoilitemsmallItem;
import woowz.wvirus.two.item.SoilitemItem;
import woowz.wvirus.two.Wvirus2Mod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.BlockItem;

public class Wvirus2ModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, Wvirus2Mod.MODID);
	public static final RegistryObject<Item> BLOCK_SOIL = block(Wvirus2ModBlocks.BLOCK_SOIL, Wvirus2ModTabs.TAB_CATEGORYNATURALBLOCK);
	public static final RegistryObject<Item> ITEM_SOIL = REGISTRY.register("item_soil", () -> new SoilitemItem());
	public static final RegistryObject<Item> ITEM_SOIL_SMALL = REGISTRY.register("item_soil_small", () -> new SoilitemsmallItem());

	private static RegistryObject<Item> block(RegistryObject<Block> block, CreativeModeTab tab) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties().tab(tab)));
	}
}
