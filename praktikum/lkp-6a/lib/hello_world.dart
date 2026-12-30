import 'package:flutter/material.dart';
import 'tema.dart';
import 'column_widget.dart';
import 'contoh_stateful.dart';
import 'row_widget.dart';
import 'ui/produk_page.dart';

class HelloWorld extends StatelessWidget {
  const HelloWorld({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Belajar Flutter')),
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            const Icon(Icons.local_cafe, size: 80, color: warnaUtama),
            const SizedBox(height: 16),
            Text(
              'Hello World',
              style: Theme.of(context).textTheme.headlineLarge,
            ),
            const SizedBox(height: 32),
            ElevatedButton(
              onPressed: () {
                Navigator.push(
                  context,
                  MaterialPageRoute(builder: (context) => const ProdukPage()),
                );
              },
              child: const Text('Lihat Produk'),
            ),
            const SizedBox(height: 12),
            ElevatedButton(
              onPressed: () {
                Navigator.push(
                  context,
                  MaterialPageRoute(builder: (context) => const ColumnWidget()),
                );
              },
              child: const Text('Contoh Column'),
            ),
            const SizedBox(height: 12),
            ElevatedButton(
              onPressed: () {
                Navigator.push(
                  context,
                  MaterialPageRoute(builder: (context) => const RowWidget()),
                );
              },
              child: const Text('Contoh Row'),
            ),
            const SizedBox(height: 12),
            ElevatedButton(
              onPressed: () {
                Navigator.push(
                  context,
                  MaterialPageRoute(builder: (context) => const ContohStateful()),
                );
              },
              child: const Text('Contoh StatefulWidget'),
            ),
          ],
        ),
      ),
    );
  }
}
