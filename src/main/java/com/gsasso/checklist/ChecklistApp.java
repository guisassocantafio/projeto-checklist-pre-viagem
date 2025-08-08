package com.gsasso.checklist;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ChecklistApp {
    public static void main(String[] args) {
        List<ChecklistItem> checklist = new ArrayList<>();
        checklist.add(new ChecklistItem("Óleo do motor"));
        checklist.add(new ChecklistItem("Calibrar pneus"));
        checklist.add(new ChecklistItem("Documentos do veículo"));
        checklist.add(new ChecklistItem("Estepe em boas condições"));
        checklist.add(new ChecklistItem("Freios funcionando"));

        Scanner scanner = new Scanner(System.in);
        System.out.println("=== CHECKLIST PRÉ-VIAGEM ===");

        for (ChecklistItem item : checklist) {
            System.out.print("Você verificou " + item.getDescription() + "? (s/n): ");
            String resposta = scanner.nextLine().trim().toLowerCase();
            if (resposta.equals("s")) {
                item.setChecked();
            }
        }

        System.out.println("\n=== STATUS FINAL DO CHECKLIST ===");
        boolean pronto = true;
        for (ChecklistItem item : checklist) {
            System.out.println(item);
            if (!item.isChecked()) {
                pronto = false;
            }
        }

        if (pronto) {
            System.out.println("\n✅ Tudo pronto para viajar!");
        } else {
            System.out.println("\n⚠️ Ainda faltam itens a verificar antes da viagem!");
        }

        scanner.close();
    }
}