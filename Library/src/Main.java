import core.IdGenerator;
import models.*;
import repo.BookRepository;
import repo.ReaderRepository;
import service.Library;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            BookRepository bookRepo = new BookRepository();
            ReaderRepository readerRepo = new ReaderRepository();
            Library library = new Library(bookRepo, readerRepo);



            while (true) {
                System.out.println("========= KÜTÜPHANE SİSTEMİ =========");
                System.out.println(" 1) Yeni Kitap Ekle");
                System.out.println(" 2) Kitap Ara (ID)");
                System.out.println(" 3) Kitap Ara (İsim)");
                System.out.println(" 4) Kitap Ara (Yazar)");
                System.out.println(" 5) Kitap Güncelle");
                System.out.println(" 6) Kitap Sil");
                System.out.println(" 7) Kategoriye Göre Listele");
                System.out.println(" 8) Yazara Göre Listele");
                System.out.println(" 9) Kitap Ödünç Al");
                System.out.println("10) Kitap İade Et");
                System.out.println("11) Faturaları Göster");
                System.out.println("12) Tüm Kitapları Listele");
                System.out.println("13) Yeni Okuyucu Ekle");
                System.out.println(" 0) Çıkış");

                int choice = readInt(sc, "Seçiminiz: ");

                if (choice == 0) {
                    System.out.println("Çıkış yapılıyor...");
                    break;
                }

                switch (choice) {
                    case 1: {
                        System.out.println("\n--- Yeni Kitap Ekle ---");
                        System.out.println("Tür: 1) Ders Kitabı  2) Jurnal  3) Dergi");
                        int type = readInt(sc, "Seçim (1-3): ");

                        String title = readLine(sc, "Kitap adı: ");
                        String authorName = readLine(sc, "Yazar adı: ");
                        double price = readDouble(sc, "Fiyat: ");

                        Author author = new Author(IdGenerator.generate(), authorName);
                        long id = IdGenerator.generate();

                        Book book;
                        if (type == 1) book = new StudyBooks(id, title, author, price);
                        else if (type == 2) book = new Journals(id, title, author, price);
                        else book = new Magazines(id, title, author, price);

                        library.newBook(book);
                        System.out.println("Kitap eklendi: " + book.display());
                        break;
                    }
                    case 2: {
                        long id = readLong(sc, "Kitap ID: ");
                        Book book = library.selectedById(id);
                        library.showBook(book);
                        break;
                    }
                    case 3: {
                        String name = readLine(sc, "Kitap adı: ");
                        List<Book> books = library.selectByName(name);
                        printBooks(books);
                        break;
                    }
                    case 4: {
                        String author = readLine(sc, "Yazar adı: ");
                        List<Book> books = library.selectByAuthor(author);
                        printBooks(books);
                        break;
                    }
                    case 5: {
                        long id = readLong(sc, "Güncellenecek kitap ID: ");
                        String newName = readLine(sc, "Yeni isim (boş = değişmez): ");
                        String priceStr = readLine(sc, "Yeni fiyat (boş = değişmez): ");
                        String newEdition = readLine(sc, "Yeni baskı (boş = değişmez): ");

                        Double newPrice = null;
                        if (!priceStr.trim().isEmpty()) {
                            try {
                                newPrice = Double.parseDouble(priceStr.trim());
                            } catch (NumberFormatException e) {
                                System.out.println("Geçersiz fiyat, atlandı.");
                            }
                        }
                        if (newName.trim().isEmpty()) newName = null;
                        if (newEdition.trim().isEmpty()) newEdition = null;

                        boolean ok = library.updateBook(id, newName, newEdition, newPrice);
                        System.out.println(ok ? "Güncellendi." : "Kitap bulunamadı.");
                        break;
                    }
                    case 6: {
                        long id = readLong(sc, "Silinecek kitap ID: ");
                        boolean ok = library.deleteBook(id);
                        System.out.println(ok ? "Silindi." : "Silinemedi (kitap ödünç verilmiş veya bulunamadı).");
                        break;
                    }
                    case 7: {
                        System.out.println("Kategori: 1) Ders Kitabı  2) Jurnal  3) Dergi");
                        int type = readInt(sc, "Seçim (1-3): ");

                        List<Book> books;
                        if (type == 1) books = library.listByCategory(StudyBooks.class);
                        else if (type == 2) books = library.listByCategory(Journals.class);
                        else books = library.listByCategory(Magazines.class);

                        printBooks(books);
                        break;
                    }
                    case 8: {
                        String author = readLine(sc, "Yazar adı: ");
                        List<Book> books = library.listByAuthor(author);
                        printBooks(books);
                        break;
                    }
                    case 9: {
                        long readerId = readLong(sc, "Okuyucu ID: ");
                        long bookId = readLong(sc, "Kitap ID: ");
                        boolean ok = library.lendBook(readerId, bookId);
                        System.out.println(ok ? "Kitap ödünç verildi." : "İşlem başarısız.");
                        break;
                    }
                    case 10: {
                        long readerId = readLong(sc, "Okuyucu ID: ");
                        long bookId = readLong(sc, "Kitap ID: ");
                        boolean ok = library.takeBackBook(readerId, bookId);
                        System.out.println(ok ? "Kitap iade edildi." : "İade başarısız.");
                        break;
                    }
                    case 11: {
                        System.out.println("\n--- Faturalar ---");
                        List<String> invoices = library.getInvoices();
                        if (invoices.isEmpty()) {
                            System.out.println("(Henüz fatura yok)");
                        } else {
                            invoices.forEach(System.out::println);
                        }
                        break;
                    }
                    case 12: {
                        System.out.println("\n--- Tüm Kitaplar ---");
                        printBooks(library.getBooks());
                        break;
                    }
                    case 13: {
                        System.out.println("\n--- Yeni Okuyucu Ekle ---");
                        String name = readLine(sc, "İsim: ");
                        System.out.println("Tip: 1) Öğrenci  2) Öğretmen");
                        int type = readInt(sc, "Seçim (1-2): ");
                        MemberType memberType = (type == 2) ? MemberType.FACULTY : MemberType.STUDENT;
                        String address = readLine(sc, "Adres: ");
                        String phone = readLine(sc, "Telefon: ");

                        long rid = IdGenerator.generate();
                        String memberId = "M" + rid;
                        MemberRecord record = new MemberRecord(memberId, name, memberType, address, phone);
                        Reader reader = new Reader(rid, name, record);
                        readerRepo.save(reader);

                        System.out.println("Okuyucu eklendi. ID=" + rid + ", İsim=" + name);
                        break;
                    }
                    default:
                        System.out.println("Geçersiz seçim!");
                }

                System.out.println();
            }

            sc.close();
        }

        private static int readInt(Scanner sc, String label) {
            System.out.print(label);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                return -1;
            }
        }

        private static long readLong(Scanner sc, String label) {
            System.out.print(label);
            try {
                return Long.parseLong(sc.nextLine().trim());
            } catch (Exception e) {
                return -1L;
            }
        }

        private static double readDouble(Scanner sc, String label) {
            System.out.print(label);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (Exception e) {
                return 0.0;
            }
        }

        private static String readLine(Scanner sc, String label) {
            System.out.print(label);
            return sc.nextLine();
        }

        private static void printBooks(List<Book> books) {
            if (books == null || books.isEmpty()) {
                System.out.println("(Kitap bulunamadı)");
                return;
            }
            for (Book book : books) {
                System.out.println(book.display());
            }
        }
    }
