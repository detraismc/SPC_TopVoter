package dark.detraismc.topvoter;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Material;

public class TopVoterConfig {

	TopVoterMain plugin;
	
	public String prefix;
	
	public String lang_bukan;
	public String lang_claim;
	public String lang_sudahclaim;
	public String lang_configreload;
	public String lang_onlyplayer;
	
	public Material gui_item_none;
	public Material gui_item_none_2;
	public String gui_name;
	
	public Material gui_claim_item;
	public String gui_claim_name;
	public List<String> gui_claim_lore;
	
	public Material gui_topvoter_item;
	public String gui_topvoter_name;
	public String gui_topvoter_lorename;
	
	public List<String> command_reward;
	
	public List<String> topvoter_player;
	public List<String> topvoter_claim;
	
	public TopVoterConfig (TopVoterMain plugin) {
		this.plugin = plugin;
		this.prefix = plugin.getConfig().getString("Prefix").replace("&", "§");
		
		this.lang_bukan = plugin.getConfig().getString("Bukan").replace("&", "§").replace("%prefix%", prefix);
		this.lang_claim = plugin.getConfig().getString("Claim").replace("&", "§").replace("%prefix%", prefix);
		this.lang_sudahclaim = plugin.getConfig().getString("SudahClaim").replace("&", "§").replace("%prefix%", prefix);
		this.lang_configreload = plugin.getConfig().getString("ConfigReload").replace("&", "§").replace("%prefix%", prefix);
		this.lang_onlyplayer = plugin.getConfig().getString("OnlyPlayer").replace("&", "§").replace("%prefix%", prefix);
		
		
		this.gui_item_none = plugin.item_u.configGetMaterial("GUI-Item-None");
		this.gui_item_none_2 = plugin.item_u.configGetMaterial("GUI-Item-None-2");
		this.gui_name = plugin.getConfig().getString("GUI-Name").replace("&", "§")
				.replace("%prefix%", this.prefix);
		
		this.gui_claim_item = plugin.item_u.configGetMaterial("GUI-ClaimTopVoter-Items");
		this.gui_claim_name = plugin.getConfig().getString("GUI-ClaimTopVoter-Name").replace("&", "§")
				.replace("%prefix%", this.prefix);
		gui_claim_lore = new ArrayList<>();
		for (String string : plugin.getConfig().getStringList("GUI-ClaimTopVoter-Lore")) {
			gui_claim_lore.add(string.replace("&", "§").replace("%prefix%", prefix));
		}
		
		this.gui_topvoter_item = plugin.item_u.configGetMaterial("GUI-ListTopVoter-Items");
		this.gui_topvoter_name = plugin.getConfig().getString("GUI-ListTopVoter-Name").replace("&", "§")
				.replace("%prefix%", this.prefix);
		this.gui_topvoter_lorename = plugin.getConfig().getString("GUI-ListTopVoter-LoreName").replace("&", "§")
				.replace("%prefix%", this.prefix);
		
		this.command_reward = plugin.getConfig().getStringList("Command-Reward");
		
		this.topvoter_player = plugin.getConfig().getStringList("TopVoter-Player");
		this.topvoter_claim = plugin.getConfig().getStringList("TopVoter-Claim");
		
	}
	
}
