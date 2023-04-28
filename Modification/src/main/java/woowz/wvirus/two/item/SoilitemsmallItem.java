
package woowz.wvirus.two.item;

import woowz.wvirus.two.init.Wvirus2ModTabs;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class SoilitemsmallItem extends Item {
	public SoilitemsmallItem() {
		super(new Item.Properties().tab(Wvirus2ModTabs.TAB_CATEGORYNATURALITEMS).stacksTo(4).rarity(Rarity.COMMON));
	}
}
