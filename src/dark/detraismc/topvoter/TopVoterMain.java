package dark.detraismc.topvoter;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import dark.detraismc.topvoter.Command.CMD_topvoter;
import dark.detraismc.topvoter.Listener.GUI_topvoter;
import dark.detraismc.topvoter.Utils.ItemUtils;
import dark.detraismc.topvoter.Utils.MessageUtils;
public class TopVoterMain extends JavaPlugin {
	
	private static TopVoterMain instance;
	
	//Deklarasi Kelas
	public MessageUtils msg;
	public ItemUtils item_u;
	public TopVoterConfig conf;
	public GUI_topvoter gui_topvoter;
	
	public boolean delaylogin;
	
	@Override
	public void onEnable()
	{
		instance = this;
		this.saveDefaultConfig();
		
		//Register Class
		msg = new MessageUtils();
		item_u = new ItemUtils();
		conf = new TopVoterConfig(this);
		gui_topvoter = new GUI_topvoter();
		
		//Register Event
		this.registerEvents();
		
		//Register Command
		this.registerCommands();
		
		msg.log(conf.prefix + " Top Voter has been enabled! by DetraisMC");
	}
	
	@Override
	public void onDisable()
	{
		msg.log(conf.prefix + " Top Voter has been disabled! by DetraisMC");
	}
	
	
	public static TopVoterMain getInstance() {
	      return instance;
	   }
	
	
	private void registerEvents() {
	      Bukkit.getPluginManager().registerEvents(gui_topvoter, this);
	   }
	
	private void registerCommands() {
		this.getCommand("topvoter").setExecutor(new CMD_topvoter(this));
	}
	
	
	// Update Config
	public void configUpdate() {
		this.reloadConfig();
		
		conf = new TopVoterConfig(this);
		gui_topvoter = new GUI_topvoter();
		
		
	}
	
	
	
}
