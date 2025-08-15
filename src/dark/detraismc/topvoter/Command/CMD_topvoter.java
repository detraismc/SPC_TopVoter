package dark.detraismc.topvoter.Command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import dark.detraismc.topvoter.TopVoterMain;
import net.md_5.bungee.api.ChatColor;

public class CMD_topvoter implements CommandExecutor {

	TopVoterMain plugin;

	public CMD_topvoter(TopVoterMain plugin) {
		this.plugin = plugin;
	}
	
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		Player p;
		if (args.length == 0) {
			if (sender instanceof Player) {
				p = (Player) sender;
				plugin.gui_topvoter.TopVoterGUI(p);
				return true;
			} else {
				p = null;
				sender.sendMessage(plugin.conf.lang_onlyplayer);
				return true;
			}
		} else {
			if (args[0].contains("reload")) {
				if (sender instanceof Player) {
					p = (Player) sender;
					if (!p.hasPermission("topvoter.reload")) {
						sender.sendMessage(ChatColor.RED + "Kau tidak mempunyai permisi untuk ini");
						return true;
					}
				}
				plugin.configUpdate();
				sender.sendMessage(plugin.conf.lang_configreload);
				return true;
			} else {
				sender.sendMessage(ChatColor.RED + "Unknown command");
			}
		}
		return true;
	}
}
