package dark.detraismc.topvoter.Utils;

import java.util.Arrays;
import java.util.List;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import dark.detraismc.topvoter.TopVoterMain;

public class ItemUtils {
	
	TopVoterMain plugin = TopVoterMain.getInstance();

	public ItemStack itemBuilder(final Material material, final String name, final String... lore) {
        final ItemStack item = new ItemStack(material, 1);
        final ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(Arrays.asList(lore));
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        item.setItemMeta(meta);
        return item;
    }
	
	public ItemStack itemBuilder(final Material material, final String name, final List<String> lore) {
        final ItemStack item = new ItemStack(material, 1);
        final ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(lore);
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        item.setItemMeta(meta);
        return item;
    }
	
	public ItemStack itemBuilder(final Material material, final String name, final List<String> lore, boolean isenchant) {
        final ItemStack item = new ItemStack(material, 1);
        final ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(lore);
        if (isenchant) meta.addEnchant(Enchantment.DURABILITY, 1, false);
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        item.setItemMeta(meta);
        return item;
    }
	
	
	public Material configGetMaterial(final String input) {
		String hasil = plugin.getConfig().getString(input);
		try {
			return Material.getMaterial(hasil);
		} catch (Exception e) {
			plugin.msg.log(plugin.conf.prefix + "&4ERROR: Config Material Error: " + input);
			return Material.STONE;
		}
        
    }
}
