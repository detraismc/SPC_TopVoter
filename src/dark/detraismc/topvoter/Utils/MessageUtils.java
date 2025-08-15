package dark.detraismc.topvoter.Utils;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import dark.detraismc.topvoter.TopVoterMain;

public class MessageUtils{
	
	public void log(String msg) {
		TopVoterMain plugin = TopVoterMain.getInstance();
		plugin.getServer().getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
	   }
	
	
	public void broadcast(String msg) {
		Bukkit.broadcastMessage(ChatColor.translateAlternateColorCodes('&', msg));
	   }
	
	
	public void Playermessage(Player p, String msg) {
		p.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
	   }
	
	public void Playermessage(CommandSender p, String msg) {
		p.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
	   }
	
	
	
	
	
	public String getProgressBar(int current, int max, int total, int totalBars, String symbol, String completedColor, String notCompletedColor){

        int percent = getPercent(current, max, total);

        int progressBars = (totalBars * percent) / 100;

        int leftOver = (totalBars - progressBars);

        StringBuilder sb = new StringBuilder();
        sb.append(ChatColor.translateAlternateColorCodes('&', completedColor));
        for (int i = 0; i < progressBars; i++) {
            sb.append(symbol);
        }
        sb.append(ChatColor.translateAlternateColorCodes('&', notCompletedColor));
        for (int i = 0; i < leftOver; i++) {
            sb.append(symbol);
        }
        return sb.toString();
    }
	
	
	
	
	
	public int getPercent(int current, int max, int total) {
		int percent = (current * max) / total;
		return percent;
	}
	
}
