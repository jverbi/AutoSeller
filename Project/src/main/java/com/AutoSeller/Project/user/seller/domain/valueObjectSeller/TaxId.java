package com.AutoSeller.Project.user.seller.domain.valueObjectSeller;

import java.util.regex.Pattern;

import com.AutoSeller.Project.Exception.ValidationObjectException;

// Para vendedores profesionales, el CIF debe ser válido según normativa española

public record TaxId(TypeSeller typeSeller, String taxId, String typeCompany) {
    
    // Formato oficial del CIF: letra inicial válida + 7 dígitos + control numérico o letra (A–J)
    private static final Pattern CIF_PATTERN = Pattern.compile("^[ABCDEFGHJKLMNPQRSUVW][0-9]{7}[0-9A-J]$");

    public TaxId {
        
        if(typeSeller == null)  {
            throw new ValidationObjectException("TypeSeller cannot be null");
        }
        if(typeSeller == TypeSeller.PROFESSIONAL) {
            if(taxId == null || taxId.isBlank()) {
                throw new ValidationObjectException("TaxId cannot be null or blank for professional sellers");
            }
            if(!CIF_PATTERN.matcher(taxId).matches()) {
                throw new ValidationObjectException("Invalid TaxId format for professional sellers");
            }
            taxId = taxId.toUpperCase().trim();
            typeCompany = mapCompanyType(taxId.charAt(0));
            if(!isValidCIF(taxId)) {
                throw new ValidationObjectException("Invalid TaxId for professional sellers");
            }


        } else {
            taxId = null;
            typeCompany = null;
        }
    }

    // La letra inicial del CIF determina el tipo de entidad jurídica según la Agencia Tributaria.
    private static String mapCompanyType(char letter) {
        return switch (letter) {
            case 'A' -> "Sociedad Anónima";
            case 'B' -> "Sociedad Limitada";
            case 'C' -> "Sociedad Colectiva";
            case 'D' -> "Sociedad Comanditaria";
            case 'E' -> "Comunidad de bienes";
            case 'F' -> "Sociedad cooperativa";
            case 'G' -> "Asociación";
            case 'H' -> "Comunidad de propietarios";
            case 'J' -> "Sociedad civil";
            case 'N' -> "Entidad extranjera";
            case 'P' -> "Corporación local";
            case 'Q' -> "Organismo público";
            case 'R' -> "Congregación religiosa";
            case 'S' -> "Órgano de la Administración";
            case 'U' -> "Unión Temporal de Empresas";
            case 'V' -> "Otros tipos";
            default -> throw new ValidationObjectException("Unknown company type for CIF letter: " + letter);
        };
    }

    // Cálculo oficial del dígito de control del CIF:
    private static int controlCalculation(String taxId) {
        int sumPar = 0;
        int sumImpar = 0;
        int sumTotal = 0;
        for(int digit = 1; digit <= 7; digit++) {
            int num = Character.getNumericValue(taxId.charAt(digit));
            if(digit % 2 == 0) {
                // - Pares (D2, D4, D6): sumar directamente
                sumPar += num;
            } else {
                // - Impares (D1, D3, D5, D7): multiplicar ×2 y sumar dígitos
                int doubleNum = num * 2;
                sumImpar += (doubleNum / 10) + (doubleNum % 10);
            }
        }
        sumTotal = sumPar + sumImpar;
        int control = 10 - (sumTotal % 10); // - Control = 10 - (suma % 10), con ajuste de 10 → 0
        return (control == 10) ? 0 : control;
    }

    // Validación del dígito de control según el tipo de entidad:
    private static boolean isValidCIF(String taxId){
    
        int controlDigit = controlCalculation(taxId);
        char firstChar = taxId.charAt(0);
        char lastChar = taxId.charAt(8);
        String controlLetters = "JABCDEFGHI";
        char expectedLetter = controlLetters.charAt(controlDigit);
        char expectedNumber = Character.forDigit(controlDigit, 10);

        switch (firstChar) {
            // - A, B, E, H → control numérico
            case 'A', 'B', 'E', 'H':
                return lastChar == expectedNumber;
            // - P, Q, R, S, W → control letra
            case 'R', 'P', 'Q', 'S', 'W':
                return lastChar == expectedLetter;
            // - C, D, F, G, J, U, V, N → ambos válidos
            case 'C', 'D', 'F', 'G', 'J', 'U', 'V', 'N':
                return lastChar == expectedLetter || lastChar == expectedNumber;
            default:
                return false;
        }
    }
}
