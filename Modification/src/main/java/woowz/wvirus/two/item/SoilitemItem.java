
package woowz.wvirus.two.item;

import woowz.wvirus.two.init.Wvirus2ModTabs;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class SoilitemItem extends Item {
	public SoilitemItem() {
		super(new Item.Properties().tab(Wvirus2ModTabs.TAB_CATEGORYNATURALITEMS).stacksTo(1).rarity(Rarity.COMMON));
	}
}
