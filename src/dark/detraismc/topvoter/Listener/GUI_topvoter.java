package dark.detraismc.topvoter.Listener;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import dark.detraismc.topvoter.TopVoterMain;

public class GUI_topvoter implements Listener {

	TopVoterMain plugin = TopVoterMain.getInstance();
	
	public void TopVoterGUI(Player p) {
		
		Inventory GUI = Bukkit.createInventory(null, 36, plugin.conf.gui_name);
		
		ItemStack Item_None = new ItemStack(plugin.conf.gui_item_none, 1);
    	for (int i=0;i<36;i++) {
    		GUI.setItem(i, Item_None);
    	}
    	ItemStack Item_None_2 = new ItemStack(plugin.conf.gui_item_none_2, 1);
    	for (int i=0;i<9;i++) {
    		GUI.setItem(i, Item_None_2);
    	}
    	
    	ItemStack gui_claim = plugin.item_u.itemBuilder(plugin.conf.gui_claim_item, 
    			plugin.conf.gui_claim_name, 
    			plugin.conf.gui_claim_lore);
    	
    	GUI.setItem(22, gui_claim);
    	
    	
    	List<String> list_topvoter = plugin.conf.topvoter_player;
    	int tv_total = list_topvoter.size();
    	int tv_size = (int) (tv_total / 10) + 1;
    	int count = 1;
    	for (int i=0;i<tv_size;i++) {
    		int count2 = 1;
    		List<String> list_gui = new ArrayList<>();
    		for (String tv_player : list_topvoter) {
    			if (count2 <= (count*10) && count2 > ((count*10)-10)) {
    				list_gui.add(plugin.conf.gui_topvoter_lorename.replace("%player%", tv_player));
    			}
    			count2 = count2 + 1;
    		}
    		count = count + 1;
    		ItemStack gui_topvoter = plugin.item_u.itemBuilder(plugin.conf.gui_topvoter_item, 
        			plugin.conf.gui_topvoter_name, 
        			list_gui);
    		GUI.setItem(i, gui_topvoter);
    	}
    	p.openInventory(GUI);
		
	}
	
	// Check for clicks on items
    @EventHandler
    public void onInventoryClick(final InventoryClickEvent e) {
    	if (e.getView().getTitle().contains(plugin.conf.gui_name)) {
            e.setCancelled(true);
            if (e.getCurrentItem() == null) return;
            if (e.getCurrentItem().getItemMeta().getDisplayName().contains(plugin.conf.gui_claim_name)) {
            	Player p = (Player) e.getWhoClicked();
            	List<String> list_topvoter = plugin.conf.topvoter_player;
            	boolean istrue = false;
            	for (String tv_player : list_topvoter) {
        			if (tv_player.contains(p.getName())) {
        				istrue = true;
        			}
        		}
            	
            	List<String> list_claim = plugin.conf.topvoter_claim;
            	boolean istrue2 = false;
            	for (String tv_player : list_claim) {
        			if (tv_player.contains(p.getName())) {
        				istrue2 = true;
        			}
        		}
            	
            	if (istrue) {
            		if (!istrue2) {
            			p.sendMessage(plugin.conf.lang_claim);
            			p.getWorld().playSound(p.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1, 1);
            			ConsoleCommandSender console = Bukkit.getServer().getConsoleSender();
            			for (String cmd : plugin.conf.command_reward) {
            				if (cmd.contains("[delay]")) {
            					Bukkit.getScheduler().runTaskLater(plugin, () -> {
            						Bukkit.dispatchCommand(console, cmd.replace("%player%", p.getName()).replace("[delay]", ""));
            		            }, 20L);
            				} else if (cmd.contains("[delay2]")) {
            					Bukkit.getScheduler().runTaskLater(plugin, () -> {
            						Bukkit.dispatchCommand(console, cmd.replace("%player%", p.getName()).replace("[delay2]", ""));
            		            }, 40L);
            				} else if (cmd.contains("[delay3]")) {
            					Bukkit.getScheduler().runTaskLater(plugin, () -> {
            						Bukkit.dispatchCommand(console, cmd.replace("%player%", p.getName()).replace("[delay3]", ""));
            		            }, 60L);
            				} else {
            					Bukkit.dispatchCommand(console, cmd.replace("%player%", p.getName()));
            				}
            			}
            			list_claim.add(p.getName());
            			
            			plugin.getConfig().set("TopVoter-Claim", list_claim);
            			plugin.saveConfig();
            			plugin.configUpdate();
            		} else {
            			p.sendMessage(plugin.conf.lang_sudahclaim);
            			p.getWorld().playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO, 1, 1);
            		}
            		
            	} else {
            		p.sendMessage(plugin.conf.lang_bukan);
            		p.getWorld().playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO, 1, 1);
            	}
            	
            }
    	}
    }
    
}
