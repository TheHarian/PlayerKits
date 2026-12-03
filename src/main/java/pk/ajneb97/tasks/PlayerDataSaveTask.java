package pk.ajneb97.tasks;

import org.bukkit.scheduler.BukkitRunnable;
import pk.ajneb97.PlayerKits;

public class PlayerDataSaveTask {

	private PlayerKits plugin;
	private boolean end;
	public PlayerDataSaveTask(PlayerKits plugin) {
		this.plugin = plugin;
		this.end = false;
	}
	
	public void end() {
		end = true;
	}
	
	public void start(int seconds) {
		long ticks = seconds* 20L;
		
		new BukkitRunnable() {
			@Override
			public void run() {
				if(end) {
					this.cancel();
				}else {
					execute();
				}
			}
			
		}.runTaskTimerAsynchronously(plugin, 0L, ticks);
	}
	
	public void execute() {
		plugin.getConfigsManager().getPlayersConfigManager().saveConfigs();
	}
}
