package model;

import java.util.List;
import java.util.ArrayList;

/**
 * NotificationService agora depende da abstração NotificationSender
 * em vez de implementações concretas (DIP - Dependency Inversion Principle)
 */
public class NotificationService {

	private final List<NotificationSender> notificationSenders;

	// Construtor que recebe as dependências (Dependency Injection)
	public NotificationService(List<NotificationSender> notificationSenders) {
		this.notificationSenders = notificationSenders != null ? 
			new ArrayList<>(notificationSenders) : new ArrayList<>();
	}

	// Construtor padrão para compatibilidade (mas não recomendado)
	public NotificationService() {
		this.notificationSenders = new ArrayList<>();
		// Adicionando implementações padrão
		this.notificationSenders.add(new EmailSender());
		this.notificationSenders.add(new SMSSender());
	}

	public void notifyUser(String message) {
		for (NotificationSender sender : notificationSenders) {
			sender.sendNotification(message);
		}
	}
	
	// Método para adicionar novos tipos de notificação dinamicamente
	public void addNotificationSender(NotificationSender sender) {
		this.notificationSenders.add(sender);
	}
}
