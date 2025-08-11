package steps;

import io.cucumber.java.pt.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class BannerSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    @Dado("que o usuário está na página inicial da plataforma Iterasys LearnWorlds")
    public void dado_usuario_esta_na_pagina_inicial() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://iterasys.learnworlds.com/home");

        // Clicar no link Sign in para abrir o modal de login
        WebElement signInLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Sign in')]")));
        signInLink.click();
    }

    @Quando("o usuário visualiza o banner promocional")
    public void quando_usuario_visualiza_o_banner() {
        // Esperar e preencher email
        WebElement emailInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='email' and contains(@class, 'sign-input')]")));
        emailInput.click();
        emailInput.clear();
        emailInput.sendKeys("email");

        // Esperar e preencher senha
        WebElement passwordInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='password' and contains(@class, 'sign-input')]")));
        passwordInput.click();
        passwordInput.clear();
        passwordInput.sendKeys("senha");  

        // Clicar no botão de login
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("submitLogin")));
        loginBtn.click();

        // Esperar até o banner ficar visível na página após login
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[contains(text(),'Now you get 20% OFF!')]")));
    }

    @E("clica no banner")
    public void e_clica_no_banner() {
        WebElement btnBanner = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[contains(text(),'Show me this offer')]]")));
        btnBanner.click();
    }

    @Então("o usuário deve ser redirecionado para a página ou oferta correspondente")
    public void entao_usuario_deve_ser_redirecionado() {
        // Aqui você pode verificar a URL ou título da página de destino, por exemplo:
        wait.until(ExpectedConditions.urlContains("offer")); // ajustar conforme URL real esperada
        String urlAtual = driver.getCurrentUrl();
        System.out.println("URL atual após clicar no banner: " + urlAtual);
    }

    @E("o link do banner deve estar ativo e funcionando corretamente")
    public void e_link_do_banner_deve_estar_ativo() {
        // Você pode testar se o botão do banner está habilitado antes de clicar (já clicou antes, mas só reforçando)
        WebElement btnBanner = driver.findElement(By.xpath("//button[.//span[contains(text(),'Show me this offer')]]"));
        if (!btnBanner.isEnabled()) {
            throw new RuntimeException("O link do banner não está ativo.");
        }
    }

    // Método para fechar o navegador após os testes
    @io.cucumber.java.After
    public void fecharBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
