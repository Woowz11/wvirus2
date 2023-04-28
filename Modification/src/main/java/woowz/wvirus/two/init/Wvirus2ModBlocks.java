
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.wvirus.two.init;

import woowz.wvirus.two.block.DirtBlock;
import woowz.wvirus.two.Wvirus2Mod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

public class Wvirus2ModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, Wvirus2Mod.MODID);
	public static final RegistryObject<Block> BLOCK_SOIL = REGISTRY.register("block_soil", () -> new DirtBlock());
}
