
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.wvirus.two.init;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;

public class Wvirus2ModTabs {
	public static CreativeModeTab TAB_CATEGORYNATURALBLOCK;
	public static CreativeModeTab TAB_CATEGORYARTIFICIALBLOCK;
	public static CreativeModeTab TAB_CATEGORYNATURALITEMS;
	public static CreativeModeTab TAB_CATEGORYTRASH;
	public static CreativeModeTab TAB_CATEGORYFOOD;
	public static CreativeModeTab TAB_CATEGORYTOOLSWEAPONSCLOTHS;
	public static CreativeModeTab TAB_CATEGORYMONSTERS;
	public static CreativeModeTab TAB_CATEGORYOTHERITEMS;
	public static CreativeModeTab TAB_CATEGORYOTHERBLOCKS;
	public static CreativeModeTab TAB_CATEGORYDEBUG;

	public static void load() {
		TAB_CATEGORYNATURALBLOCK = new CreativeModeTab("tabcategorynaturalblock") {
			@Override
			public ItemStack makeIcon() {
				return new ItemStack(Wvirus2ModItems.ITEM_SOIL.get());
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		};
		TAB_CATEGORYARTIFICIALBLOCK = new CreativeModeTab("tabcategoryartificialblock") {
			@Override
			public ItemStack makeIcon() {
				return new ItemStack(Wvirus2ModItems.ITEM_SOIL.get());
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		};
		TAB_CATEGORYNATURALITEMS = new CreativeModeTab("tabcategorynaturalitems") {
			@Override
			public ItemStack makeIcon() {
				return new ItemStack(Wvirus2ModItems.ITEM_SOIL.get());
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		};
		TAB_CATEGORYTRASH = new CreativeModeTab("tabcategorytrash") {
			@Override
			public ItemStack makeIcon() {
				return new ItemStack(Wvirus2ModItems.ITEM_SOIL.get());
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		};
		TAB_CATEGORYFOOD = new CreativeModeTab("tabcategoryfood") {
			@Override
			public ItemStack makeIcon() {
				return new ItemStack(Wvirus2ModItems.ITEM_SOIL.get());
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		};
		TAB_CATEGORYTOOLSWEAPONSCLOTHS = new CreativeModeTab("tabcategorytoolsweaponscloths") {
			@Override
			public ItemStack makeIcon() {
				return new ItemStack(Wvirus2ModItems.ITEM_SOIL.get());
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		};
		TAB_CATEGORYMONSTERS = new CreativeModeTab("tabcategorymonsters") {
			@Override
			public ItemStack makeIcon() {
				return new ItemStack(Wvirus2ModItems.ITEM_SOIL.get());
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		};
		TAB_CATEGORYOTHERITEMS = new CreativeModeTab("tabcategoryotheritems") {
			@Override
			public ItemStack makeIcon() {
				return new ItemStack(Wvirus2ModItems.ITEM_SOIL.get());
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		};
		TAB_CATEGORYOTHERBLOCKS = new CreativeModeTab("tabcategoryotherblocks") {
			@Override
			public ItemStack makeIcon() {
				return new ItemStack(Wvirus2ModItems.ITEM_SOIL.get());
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		};
		TAB_CATEGORYDEBUG = new CreativeModeTab("tabcategorydebug") {
			@Override
			public ItemStack makeIcon() {
				return new ItemStack(Wvirus2ModItems.ITEM_SOIL.get());
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		};
	}
}
