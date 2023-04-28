
package woowz.wvirus.two.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTab;

public class SoilitemsmallItem extends Item {
	public SoilitemsmallItem() {
		super(new Item.Properties().tab(CreativeModeTab.TAB_BUILDING_BLOCKS).stacksTo(4).rarity(Rarity.COMMON));
	}
}
