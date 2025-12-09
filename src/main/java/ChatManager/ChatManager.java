package ChatManager;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

public final class ChatManager extends JavaPlugin implements Listener {

    public static boolean chatMuted = false;

    @Override
    public void onEnable() {
        getCommand("ClearChat").setExecutor(new ClearChat());
        getCommand("MuteChat").setExecutor(new MuteChat());
        getServer().getPluginManager().registerEvents(this, this);
        Bukkit.getLogger().info("Chat Manager plugin has been enabled successfully!");
    }

    @Override
    public void onDisable() {
        Bukkit.getLogger().info("Chat Manager plugin has been enabled successfully!");
    }

    @EventHandler
    public void onPlayerChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        String message = event.getMessage();

        if (chatMuted) {
            if (!player.hasPermission("chatmanager.mutechat.bypass")) {
                event.setCancelled(true);
                event.getPlayer().sendMessage(ChatColor.RED + "Sorry, chat is currently muted!");
            }
        }
    }
}
