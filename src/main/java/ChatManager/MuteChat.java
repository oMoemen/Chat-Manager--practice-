package ChatManager;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class MuteChat implements CommandExecutor{


    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String [] args) {
        if (!(sender instanceof Player)) {
            ChatManager.chatMuted = !ChatManager.chatMuted;
            Bukkit.broadcastMessage(ChatColor.RED + "Chat has been " + (ChatManager.chatMuted ? "muted" : "unmuted") + " by " + ChatColor.DARK_RED + "Console");
            return true;
        } else {
            Player player = (Player) sender;
            String playerName = player.getName();

            ChatManager.chatMuted = !ChatManager.chatMuted;
            Bukkit.broadcastMessage(ChatColor.RED + "Chat has been " + (ChatManager.chatMuted ? "muted" : "unmuted") + " by " + ChatColor.DARK_RED + playerName);
            return true;
        }
    }
}