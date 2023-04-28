
package woowz.wvirus.two.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTab;

public class SoilitemItem extends Item {
	public SoilitemItem() {
		super(new Item.Properties().tab(CreativeModeTab.TAB_BUILDING_BLOCKS).stacksTo(1).rarity(Rarity.COMMON));
	}
}
